import { createRouter, createWebHistory } from 'vue-router';
import Home from './views/Home.vue';
import Callback from './views/Callback.vue';
import App from './App.vue';

const routes = [
  {
    path: '/',
    component: Home,
    meta: { requiresAuth: false }
  },
  {
    path: '/callback',
    component: Callback
  }
  // Puedes agregar más rutas aquí
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router;