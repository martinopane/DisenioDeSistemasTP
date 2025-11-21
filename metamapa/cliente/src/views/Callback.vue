<template>
  <div class="min-h-[80vh] flex flex-col items-center justify-center bg-gray-50">
    <div class="bg-white p-8 rounded-xl shadow-lg flex flex-col items-center max-w-md w-full">
      <div class="animate-spin rounded-full h-16 w-16 border-4 border-gray-200 border-t-secondary mb-6"></div>

      <h2 class="text-2xl font-bold text-gray-800 mb-2">Autenticando...</h2>
      <p class="text-gray-500 text-center">
        Estamos verificando tus credenciales con MetaMapa Seguro.
        Por favor, aguardá un instante.
      </p>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from 'vue';
import { handleCallback } from '../auth/authService';
import { useRouter } from 'vue-router';

const router = useRouter();

onMounted(async () => {
  try {
    await handleCallback();
    // Login exitoso -> ir al Home o donde estaba
    router.push('/');
  } catch (err) {
    console.error("Error en callback:", err);
    router.push('/'); // Si falla, volver al inicio
  }
});
</script>