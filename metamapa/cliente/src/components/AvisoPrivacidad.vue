<script setup>
import { ref, onMounted } from 'vue';

const visible = ref(false);

onMounted(() => {
  const aceptado = localStorage.getItem('privacidad_aceptada');
  if (!aceptado) {
    visible.value = true;
  }
});

const aceptar = () => {
  localStorage.setItem('privacidad_aceptada', 'true');
  visible.value = false;
};
</script>

<template>
  <transition name="fade">
    <div v-if="visible" class="fixed inset-0 z-50 flex items-center justify-center p-4">

      <div class="absolute inset-0 bg-slate-900/60 backdrop-blur-sm" aria-hidden="true"></div>

      <div class="relative bg-white dark:bg-slate-800 rounded-xl shadow-2xl max-w-lg w-full p-8 text-center border border-slate-200 dark:border-slate-700 transform transition-all scale-100">

        <div class="mb-5 text-indigo-500">
          <svg xmlns="http://www.w3.org/2000/svg" class="h-16 w-16 mx-auto" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
          </svg>
        </div>

        <h2 class="text-2xl font-bold text-slate-800 dark:text-white mb-3 tracking-tight">
          Tu privacidad es importante
        </h2>

        <p class="text-slate-600 dark:text-slate-300 mb-8 leading-relaxed">
          En <strong>Metamapa</strong> utilizamos cookies y almacenamiento local para asegurar el correcto funcionamiento del sistema.
          Al continuar, aceptas nuestra política de recopilación de datos según lo establecido en el TP de Diseño de Sistemas.
        </p>

        <button
            @click="aceptar"
            class="w-full bg-indigo-600 hover:bg-indigo-700 text-white font-bold py-3 px-6 rounded-lg transition duration-200 ease-in-out transform hover:-translate-y-0.5 shadow-lg focus:outline-none focus:ring-4 focus:ring-indigo-500/30"
        >
          Entendido, aceptar y continuar
        </button>
      </div>
    </div>
  </transition>
</template>

<style scoped>
/* Animación suave de entrada/salida */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>