<template>
  <button class="button" @click="newNote()">Create new</button>
  <h2>List</h2>
  <div class="sort-options">
    <label for="sort-select">Sort by:</label>
    <select id="sort-select" v-model="sortOption">
      <option value="created-desc">Created: Newest first</option>
      <option value="created-asc">Created: Oldest first</option>
      <option value="updatedAt-desc">Updated: Newest first</option>
      <option value="updatedAt-asc">Updated: Oldest first</option>
      <option value="title-asc">Title A-Z</option>
      <option value="title-desc">Title Z-A</option>
    </select>
  </div>
  <div v-if="sortedNotes.length === 0">
    No notes yet. Create one above!
  </div>
  <div v-else class="notes-list">
    <article 
      v-for="n in sortedNotes" :key="n.id"
      @click="openNote(n)"
      class="note"
    >
      <div class="content">
        <h3>{{ n.title }}</h3>
        <p>
          {{ n.content }}
        </p>
      </div>
      <small>Created: {{ new Date(n.createdAt).toLocaleDateString() }}</small>
    </article>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import type { Note } from '../types';

const URL = 'http://localhost:8080/api';

const router = useRouter();
const notes = ref<Note[]>([]);

const sortOption = ref('updatedAt-desc');

const sortedNotes = computed(() => {
  const arr = [...notes.value];
  switch (sortOption.value) {
    case 'created-desc':
      return arr.sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime());
    case 'created-asc':
      return arr.sort((a, b) => new Date(a.createdAt).getTime() - new Date(b.createdAt).getTime());
    case 'updatedAt-desc':
      return arr.sort((a, b) => new Date(b.updatedAt).getTime() - new Date(a.updatedAt).getTime());
    case 'updatedAt-asc':
      return arr.sort((a, b) => new Date(a.updatedAt).getTime() - new Date(b.updatedAt).getTime());
    case 'title-asc':
      return arr.sort((a, b) => a.title.localeCompare(b.title));
    case 'title-desc':
      return arr.sort((a, b) => b.title.localeCompare(a.title));
    default:
      return arr;
  }
});

async function fetchNotes() {
  const res = await fetch(`${URL}/notes`);
  if (!res.ok) {
    throw new Error(await res.text());
  } 
  const data = await res.json();
  notes.value = data.content;
}

function openNote(note: Note) {
  router.push({ name: 'notes-detail', params: { id: note.id } });
}

function newNote() {
  router.push({ name: 'new' });
}

onMounted(fetchNotes);
</script>

<style scoped>
.notes-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  gap: .75rem;
}
.notes-list .note {
  cursor: pointer;
  border: 1px solid rgb(0 0 0 / 0.2);
  border-radius: .5rem;
  padding: .75rem;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}
.notes-list .note .content {
  display: flex;
  flex-direction: column;
}
.notes-list .note:hover {
  box-shadow: 0 2px 8px rgb(0 0 0 / 0.2);
}
.notes-list .note h3 {
  margin: .25rem 0 0;
}
.notes-list .note p {
  margin: .5rem 0;
  color: #555;
  white-space: pre-line;
  max-height: 6rem;
  overflow: hidden;
}
.button {
  background: #007bff;
  color: white;
  border: none;
  padding: .5rem 1rem;
  border-radius: .5rem;
  cursor: pointer;
  margin-bottom: 1rem;
  max-width: 140px;
}
.sort-options {
  margin-bottom: 1rem;
  display: flex;
  align-items: center;
  gap: .5rem;
}
</style>