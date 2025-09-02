<template>
  <button class="button back" @click="backToList()">Back to the list</button>
  <div class="note">
    <div class="title">
      <h2>{{title}}</h2>
    </div>
    <div class="text">
      <span>{{ content }}</span>
    </div>
    <button class="button" @click="edit()">Edit</button>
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

function edit() {
  router.push({ name: 'edit', params: { id: id.value } });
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
  border: 1px solid rgba(0,0,0,0.4);
  border-radius: .5rem;
  padding: .5rem;
  width: 100%;
}
.text {
  margin-bottom: 1rem;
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