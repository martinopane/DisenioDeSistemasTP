<template>
  <div class="min-h-screen flex items-center justify-center bg-slate-900 px-4">
    <div class="max-w-md w-full space-y-8 bg-slate-800 p-8 rounded-xl shadow-2xl border border-slate-700">

      <div class="text-center">
        <div class="mx-auto flex items-center justify-center h-12 w-12 rounded-full bg-indigo-900/50 mb-4">
          <svg class="h-6 w-6 text-indigo-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 7a2 2 0 012 2m4 0a6 6 0 01-7.743 5.743L11 17H9v2H7v2H4a1 1 0 01-1-1v-2.586a1 1 0 01.293-.707l5.964-5.964A6 6 0 1121 9z" />
          </svg>
        </div>
        <h2 class="text-2xl font-bold text-white">Recuperar Contraseña</h2>
        <p class="mt-2 text-sm text-slate-400">
          Ingresa tu correo electrónico y te enviaremos instrucciones para restablecer tu acceso.
        </p>
      </div>

      <form class="mt-8 space-y-6" @submit.prevent="enviarSolicitud">

        <div v-if="mensajeExito" class="bg-emerald-900/30 border border-emerald-600/50 text-emerald-200 p-4 rounded text-sm text-center animate-fade-in">
          {{ mensajeExito }}
        </div>

        <div v-else class="space-y-4">
          <div>
            <label for="email" class="sr-only">Correo Electrónico</label>
            <input v-model="email" id="email" name="email" type="email" required
                   class="appearance-none relative block w-full px-3 py-3 border border-slate-600 placeholder-slate-500 text-white bg-slate-900 rounded-md focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 focus:z-10 sm:text-sm"
                   placeholder="tu@email.com" />
          </div>

          <button type="submit" :disabled="loading"
                  class="group relative w-full flex justify-center py-3 px-4 border border-transparent text-sm font-medium rounded-md text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 transition-all disabled:opacity-50 disabled:cursor-not-allowed">
            <span v-if="loading" class="absolute left-0 inset-y-0 flex items-center pl-3">
              <svg class="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
            </span>
            {{ loading ? 'Enviando...' : 'Enviar Enlace de Recuperación' }}
          </button>
        </div>

        <div class="text-center mt-4">
          <router-link to="/login" class="font-medium text-indigo-400 hover:text-indigo-300 transition-colors text-sm flex items-center justify-center gap-2">
            ← Volver al inicio de sesión
          </router-link>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import axiosAdmin from '../api/axiosAdmin';

const email = ref('');
const loading = ref(false);
const mensajeExito = ref('');

const enviarSolicitud = async () => {
  loading.value = true;
  mensajeExito.value = '';
  try {
    const { data } = await axiosAdmin.post('/api/auth/recuperar-password', { email: email.value });
    // Simulamos un pequeño delay para que se sienta el proceso
    setTimeout(() => {
      mensajeExito.value = data.mensaje;
    }, 1000);
  } catch (error) {
    console.error(error);
    alert("Error al conectar con el servidor. Inténtalo más tarde.");
  } finally {
    setTimeout(() => { loading.value = false; }, 1000);
  }
};
</script>

<style scoped>
.animate-fade-in {
  animation: fadeIn 0.5s ease-out;
}
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(-5px); }
  to { opacity: 1; transform: translateY(0); }
}
</style>