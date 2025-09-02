import { createRouter, createWebHistory } from 'vue-router';
import NotesList from './pages/NotesList.vue';
import NotesDetail from './pages/NotesDetail.vue';
import NotesNew from './pages/NotesNew.vue';
import NotesEdit from './pages/NotesEdit.vue';

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: 'notes' },
    { path: '/notes', name: 'notes', component: NotesList },
    { path: '/notes/:id', name: 'notes-detail', component: NotesDetail, props: true },
    { path: '/notes/new', name: 'new', component: NotesNew },
    { path: '/notes/edit/:id', name: 'edit', component: NotesEdit },
  ],
});

export default router;
