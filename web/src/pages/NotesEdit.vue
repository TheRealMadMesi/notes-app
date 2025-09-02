<template>
  <button class="button back" @click="backToList()">Back to the list</button>
  <div class="note">
    <h2>Edit Note</h2>
    <label>
      <div>Title</div>
      <input class="title" v-model="title" />
    </label>

    <label>
      <div>Content</div>
      <textarea class="content" v-model="content" rows="10"></textarea>
    </label>

    <div class="buttons">
      <button class="button" @click="save">Save</button>
      <button class="button delete" @click="removeNote">Delete</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import type { Note } from '../types';

const URL = 'http://localhost:8080/api';

const route = useRoute();
const router = useRouter();
const id = ref<number>(Number(route.params.id));

const note = ref<Note | null>(null);

const title = ref('');
const content = ref('');

async function load() {
  const res = await fetch(`${URL}/notes/${id.value}`);
  if (!res.ok) throw new Error(await res.text());
  const data: Note = await res.json();
  note.value = data;
  title.value = data.title;
  content.value = data.content;
}

async function save() {
  const res = await fetch(`${URL}/notes/${id.value}`, {
    method: 'PATCH',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ title: title.value, content: content.value })
  });
  if (!res.ok) { 
    throw new Error(await res.text()); 
  }
  note.value = await res.json();
  router.push({ name: 'notes-detail', params: { id: id.value } });
}

async function removeNote() {
  if (!confirm('Delete this note?')) return;
  const res = await fetch(`${URL}/notes/${id.value}`, { method: 'DELETE' });
  if (!res.ok) {
    throw new Error(await res.text()); 
  }
  backToList();
}

function backToList() {
  router.push({ name: 'notes' });
}

onMounted(load);
watch(() => route.params.id, (v) => { id.value = Number(v); load(); });
</script>

<style scoped>
.note {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}
input, textarea {
  border: 1px solid rgba(0,0,0,0.4);
  border-radius: .5rem;
  padding: .5rem;
  width: 100%;
}
.buttons {
  display: flex;
  gap: 1rem;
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
.button.back {
  background: #fff;
  color: #000;
  border: 1px solid #000;
}
.button.delete {
  background: #dc3545;
}
</style>