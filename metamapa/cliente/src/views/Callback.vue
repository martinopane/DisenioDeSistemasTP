<template>
  <div class="min-h-screen flex flex-col items-center justify-center bg-[#0f172a] text-white p-4">

    <div v-if="!error" class="text-center">
      <div class="animate-spin rounded-full h-16 w-16 border-t-4 border-b-4 border-indigo-500 mx-auto mb-6"></div>
      <h2 class="text-2xl font-bold mb-2">Autenticando...</h2>
      <p class="text-slate-400">Estamos verificando tus credenciales...</p>
    </div>

    <div v-else class="max-w-md bg-slate-800 p-8 rounded-lg shadow-lg border border-red-500/30 text-center">
      <div class="text-red-500 mb-4">
        <svg xmlns="http://www.w3.org/2000/svg" class="h-16 w-16 mx-auto" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
        </svg>
      </div>
      <h3 class="text-xl font-bold text-white mb-2">Error de Autenticación</h3>
      <p class="text-slate-300 mb-6 break-words text-sm">{{ error }}</p>

      <button @click="irAlHome" class="w-full bg-indigo-600 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded transition">
        Volver al Inicio
      </button>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { handleCallback } from '../auth/authService';

const router = useRouter();
const error = ref(null);

onMounted(async () => {
  try {
    await handleCallback();
    // Si todo sale bien, vamos al home
    router.push('/');
  } catch (err) {
    console.error("Error en callback:", err);
    // Mostramos el error en pantalla en lugar de colgar
    if (err.message && err.message.includes("No matching state")) {
      error.value = "Tu sesión de login expiró. Por favor, vuelve a intentar iniciar sesión.";
    } else {
      error.value = err.message || "Error desconocido al procesar el login.";
    }
  }
});

const irAlHome = () => {
  router.push('/');
};
</script>