<script setup>
import { ref, onMounted, onUnmounted } from 'vue';
import { login, getUser, logout } from './auth/authService.js';
import { mgr } from './auth/authService.js';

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

<template>
  <router-view />
</template>