<template>
  <div v-if="user && !user.expired">
    <p>Bienvenido, {{ user.profile.name || user.profile.preferred_username }}</p>
    <button @click="handleLogout">Cerrar sesión</button>
    <!-- Contenido para usuarios autenticados -->
  </div>
  <div v-else>
    <p>Bienvenido, visitante</p>
    <button @click="login">Iniciar sesión</button>
    <!-- Contenido para visitantes -->
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue';
import { login, getUser, logout } from '../auth/authService.js';
import { mgr } from '../auth/authService.js';

const user = ref(null);

const loadUser = async () => {
  user.value = await getUser();
};

const handleUserLoaded = (event) => {
  if (event && event.detail) {
    user.value = event.detail;
  }
};

onMounted(() => {
  loadUser();
  mgr.events.addUserLoaded(loadUser);
  window.addEventListener('user-loaded', handleUserLoaded);
});

onUnmounted(() => {
  mgr.events.removeUserLoaded(loadUser);
  window.removeEventListener('user-loaded', handleUserLoaded);
});

function handleLogout() {
  logout();
}
</script>