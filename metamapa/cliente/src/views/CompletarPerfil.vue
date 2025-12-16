<template>
  <div class="min-h-screen flex items-center justify-center bg-slate-900 px-4">
    <div class="max-w-md w-full space-y-8 bg-slate-800 p-8 rounded-xl shadow-2xl border border-slate-700">

      <div class="text-center">
        <h2 class="text-3xl font-extrabold text-white">Completar Perfil</h2>
        <p class="mt-2 text-sm text-slate-400">
          Para continuar, necesitamos algunos datos adicionales obligatorios.
        </p>
      </div>

      <form class="mt-8 space-y-6" @submit.prevent="guardarDatos">
        <div class="space-y-4">
          <div>
            <label for="nombre" class="block text-sm font-medium text-slate-300">Nombre</label>
            <input v-model="form.nombre" id="nombre" type="text" required
                   class="mt-1 block w-full px-3 py-2 bg-slate-900 border border-slate-600 rounded-md text-white placeholder-slate-500 focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
                   placeholder="Tu nombre" />
          </div>

          <div>
            <label for="apellido" class="block text-sm font-medium text-slate-300">Apellido</label>
            <input v-model="form.apellido" id="apellido" type="text" required
                   class="mt-1 block w-full px-3 py-2 bg-slate-900 border border-slate-600 rounded-md text-white placeholder-slate-500 focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
                   placeholder="Tu apellido" />
          </div>

          <div>
            <label for="fechaNacimiento" class="block text-sm font-medium text-slate-300">Fecha de Nacimiento</label>
            <input v-model="form.fechaNacimiento" id="fechaNacimiento" type="date" required
                   class="mt-1 block w-full px-3 py-2 bg-slate-900 border border-slate-600 rounded-md text-white placeholder-slate-500 focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm" />
          </div>
        </div>

        <div>
          <button type="submit" :disabled="loading"
                  class="group relative w-full flex justify-center py-3 px-4 border border-transparent text-sm font-medium rounded-md text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 transition-all disabled:opacity-50">
            <span v-if="loading" class="absolute left-0 inset-y-0 flex items-center pl-3">
               <svg class="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
            </span>
            {{ loading ? 'Guardando...' : 'Guardar y Continuar' }}
          </button>
        </div>

        <p v-if="error" class="text-center text-red-400 text-sm font-bold">{{ error }}</p>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import axiosClient from '../api/axiosClient';
import { userStore } from '../stores/userStore';

const router = useRouter();
const loading = ref(false);
const error = ref('');
const form = ref({
  nombre: '',
  apellido: '',
  fechaNacimiento: ''
});

const guardarDatos = async () => {
  loading.value = true;
  error.value = '';

  try {
    // CORRECCIÓN: Quitamos "/api" porque ya está incluido en la baseURL de axiosClient
    await axiosClient.post('/me/completar-perfil', form.value);

    // Actualizamos el store para indicar que ya completó
    userStore.setProfileComplete(true);

    router.push('/');
  } catch (e) {
    console.error(e);
    error.value = e.response?.data?.result || e.response?.data || "Error al guardar datos.";
  } finally {
    loading.value = false;
  }
};
</script>