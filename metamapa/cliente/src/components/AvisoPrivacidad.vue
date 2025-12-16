<template>
  <div>
    <transition name="fade">
      <div v-if="mostrar && !minimizado" class="fixed inset-0 z-[9999] flex items-end sm:items-center justify-center p-4 bg-slate-900/60 backdrop-blur-sm">
        <div class="bg-white dark:bg-slate-800 rounded-xl shadow-2xl w-full max-w-lg overflow-hidden border border-slate-200 dark:border-slate-700 transform transition-all">

          <div class="p-6">
            <div class="flex items-start gap-4">
              <div class="flex-shrink-0 bg-indigo-100 dark:bg-indigo-900/30 p-3 rounded-full">
                <svg class="w-6 h-6 text-indigo-600 dark:text-indigo-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
                </svg>
              </div>
              <div>
                <h3 class="text-lg font-bold text-slate-900 dark:text-white">Privacidad y Cookies</h3>
                <p class="mt-2 text-sm text-slate-600 dark:text-slate-300 leading-relaxed">
                  Utilizamos cookies para mejorar tu experiencia. Al continuar navegando, aceptas nuestra política de privacidad.
                </p>
              </div>
            </div>

            <div class="mt-6 flex flex-col sm:flex-row gap-3 sm:justify-end">
              <button
                  @click="minimizar"
                  class="px-4 py-2 text-sm font-medium text-slate-700 dark:text-slate-300 hover:bg-slate-100 dark:hover:bg-slate-700 rounded-lg transition-colors"
              >
                Ahora no
              </button>
              <button
                  @click="aceptar"
                  class="px-4 py-2 text-sm font-medium text-white bg-indigo-600 hover:bg-indigo-700 rounded-lg shadow-sm transition-colors flex items-center justify-center gap-2"
              >
                Aceptar
              </button>
            </div>
          </div>
        </div>
      </div>
    </transition>

    <transition name="slide-up">
      <div v-if="mostrar && minimizado" class="fixed bottom-4 left-4 z-[9998] bg-white dark:bg-slate-800 border border-slate-200 dark:border-slate-700 shadow-2xl rounded-lg p-4 w-64 flex flex-col gap-3">

        <div class="flex items-center gap-2">
          <svg class="w-5 h-5 text-indigo-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
          </svg>
          <p class="text-xs font-medium text-slate-600 dark:text-slate-300">
            Experiencia limitada (Cookies).
          </p>
        </div>

        <button
            @click="aceptar"
            class="w-full py-2 bg-indigo-600 hover:bg-indigo-700 text-white text-xs font-bold rounded transition-colors uppercase tracking-wide"
        >
          Aceptar Cookies
        </button>
      </div>
    </transition>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const mostrar = ref(false);
const minimizado = ref(false);

onMounted(() => {
  const aceptado = localStorage.getItem('cookies_aceptadas');
  if (!aceptado) {
    // Retraso inicial para no ser brusco
    setTimeout(() => {
      mostrar.value = true;
    }, 1000);
  }
});

const aceptar = () => {
  localStorage.setItem('cookies_aceptadas', 'true');
  mostrar.value = false;
};

const minimizar = () => {
  minimizado.value = true;
};
</script>

<style scoped>
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

.slide-up-enter-active,
.slide-up-leave-active {
  transition: all 0.4s cubic-bezier(0.16, 1, 0.3, 1); /* Efecto suave */
}
.slide-up-enter-from,
.slide-up-leave-to {
  transform: translateY(20px);
  opacity: 0;
}
</style>