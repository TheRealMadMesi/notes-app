<template>
  <button class="button back" @click="backToList()">Back to the list</button>
  <div class="note-new">
    <h2>New Note</h2>
    <input v-model="title" placeholder="Title" />
    <textarea v-model="content" rows="4" placeholder="Content"></textarea>
    <button class="button" @click="createNote">Save</button>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import type { Note } from '../types';

const URL = 'http://localhost:8080/api';

const router = useRouter();

const title = ref('');
const content = ref('');


async function createNote() {
  if (!title.value.trim() || !content.value.trim()) return;
  const res = await fetch(`${URL}/notes`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ title: title.value, content: content.value })
  });
  if (!res.ok) throw new Error(await res.text());
  const created: Note = await res.json();
  router.push({ name: 'notes', params: { id: created.id } });
}

function backToList() {
  router.push({ name: 'notes' });
}

</script>

<style scoped>
.note-new {
  display: flex;
  flex-direction: column;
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
input, textarea {
  border: 1px solid rgba(0,0,0,0.4);
  border-radius: .5rem;
  padding: .5rem;
}
</style>