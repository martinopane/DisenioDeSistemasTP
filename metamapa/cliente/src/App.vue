<template>
  <main class="container">
    <h1>¡Hola mundo! 👋</h1>
    <!-- <p>API_URL desde config.js: {{ config.API_URL }}</p> -->
  </main>
</template>

<script setup>
const config = window.__APP_CONFIG__ || { API_URL: '(no definido)' };
</script>

<style>
body {
  font-family: sans-serif;
  background: #f8fafc;
  color: #333;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  margin: 0;
}
h1 {
  color: #42b883;
}
</style>