<script setup>
import { ref, onUnmounted, watch } from 'vue';

const menuAbierto = ref(false);
const escalaTexto = ref(100);
const altoContraste = ref(false);
const escalaGrises = ref(false);
const narradorActivo = ref(false);

const modoDaltonismo = ref(null);

const toggleMenu = () => {
  menuAbierto.value = !menuAbierto.value;
};


const aplicarFiltrosGlobales = () => {
  let filtros = [];
  let clasesHtml = [];

  // 1. Contraste
  if (altoContraste.value) {
    filtros.push('contrast(150%) brightness(90%)');
    clasesHtml.push('contrast-more');
  }


  if (escalaGrises.value) {
    filtros.push('grayscale(100%)');
  }


  if (modoDaltonismo.value) {

    filtros.push(`url(#filter-${modoDaltonismo.value})`);
  }
  document.body.style.filter = filtros.join(' ');


  document.documentElement.classList.remove('contrast-more');
  if (clasesHtml.length > 0) {
    document.documentElement.classList.add(...clasesHtml);
  }
};




const cambiarTexto = (incremento) => {
  escalaTexto.value += incremento;
  if (escalaTexto.value < 100) escalaTexto.value = 100;
  if (escalaTexto.value > 150) escalaTexto.value = 150;
  document.documentElement.style.fontSize = `${escalaTexto.value}%`;
};

const toggleContraste = () => {
  altoContraste.value = !altoContraste.value;
  if(altoContraste.value) escalaGrises.value = false; // Desactivar grises si se activa contraste
  aplicarFiltrosGlobales();
};

const toggleGrises = () => {
  escalaGrises.value = !escalaGrises.value;
  if(escalaGrises.value) altoContraste.value = false; // Desactivar contraste si se activa grises
  aplicarFiltrosGlobales();
};


const setDaltonismo = (modo) => {

  modoDaltonismo.value = modoDaltonismo.value === modo ? null : modo;
  aplicarFiltrosGlobales();
};

// --- Lógica del Narrador (Igual que antes) ---
const synth = window.speechSynthesis;

const leerElemento = (e) => {
  if (e.target.closest('.widget-accesibilidad')) return;
  synth.cancel();
  let texto = e.target.innerText || e.target.alt || e.target.getAttribute('aria-label');

  if (texto && texto.trim().length > 0) {
    e.target.style.outline = '2px solid #2563EB';
    setTimeout(() => { e.target.style.outline = ''; }, 1000);

    const utterance = new SpeechSynthesisUtterance(texto);
    utterance.lang = 'es-ES';
    utterance.rate = 1;
    synth.speak(utterance);
  }
};

const toggleNarrador = () => {
  narradorActivo.value = !narradorActivo.value;

  if (narradorActivo.value) {
    document.addEventListener('click', leerElemento);
    const intro = new SpeechSynthesisUtterance("Narrador activado.");
    intro.lang = 'es-ES';
    synth.speak(intro);
  } else {
    document.removeEventListener('click', leerElemento);
    synth.cancel();
  }
};

onUnmounted(() => {
  document.removeEventListener('click', leerElemento);
  synth.cancel();
});

const resetear = () => {
  escalaTexto.value = 100;
  altoContraste.value = false;
  escalaGrises.value = false;
  modoDaltonismo.value = null;
  if(narradorActivo.value) toggleNarrador();

  document.documentElement.style.fontSize = '';
  aplicarFiltrosGlobales();
};
</script>

<template>
  <div class="fixed bottom-5 right-5 z-[100] font-sans widget-accesibilidad">
    <button
        @click="toggleMenu"
        class="bg-blue-600 hover:bg-blue-700 text-white rounded-full p-4 shadow-lg transition-all transform hover:scale-105 focus:outline-none focus:ring-4 focus:ring-blue-300"
        aria-label="Abrir menú de accesibilidad"
        title="Herramientas de Accesibilidad"
    >
      <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="w-8 h-8">
        <path stroke-linecap="round" stroke-linejoin="round" d="M10.5 6h9.75M10.5 6a1.5 1.5 0 1 1-3 0m3 0a1.5 1.5 0 1 0-3 0M3.75 6H7.5m3 12h9.75m-9.75 0a1.5 1.5 0 0 1-3 0m3 0a1.5 1.5 0 0 0-3 0m-3.75 0H7.5m9-6h3.75m-3.75 0a1.5 1.5 0 0 1-3 0m3 0a1.5 1.5 0 0 0-3 0m-9.75 0h9.75" />
      </svg>
    </button>

    <div v-if="menuAbierto" class="absolute bottom-20 right-0 bg-white dark:bg-gray-800 rounded-lg shadow-xl p-4 w-80 border border-gray-200 dark:border-gray-700 flex flex-col gap-3 transition-all animate-fade-in-up max-h-[80vh] overflow-y-auto">
      <h3 class="text-lg font-semibold text-gray-800 dark:text-white border-b pb-2 mb-1 flex items-center gap-2">
        <span>♿</span> Accesibilidad
      </h3>

      <div class="flex flex-col gap-2">
        <span class="text-xs font-bold text-gray-500 uppercase">Visión General</span>
        <div class="flex items-center justify-between bg-gray-50 dark:bg-gray-700/50 p-2 rounded">
          <span class="text-sm text-gray-700 dark:text-gray-300">Tamaño Texto</span>
          <div class="flex gap-2">
            <button @click="cambiarTexto(-10)" class="bg-gray-200 hover:bg-gray-300 dark:bg-gray-700 dark:hover:bg-gray-600 px-3 py-1 rounded text-sm font-bold transition">A-</button>
            <button @click="cambiarTexto(10)" class="bg-gray-200 hover:bg-gray-300 dark:bg-gray-700 dark:hover:bg-gray-600 px-3 py-1 rounded text-sm font-bold transition">A+</button>
          </div>
        </div>

        <button @click="toggleContraste" class="btn-accesibilidad" :class="{'activo': altoContraste}">
          <span class="flex items-center gap-2"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 3v1m0 16v1m9-9h-1M4 12H3m15.364 6.364l-.707-.707M6.343 6.343l-.707-.707m12.728 0l-.707.707M6.343 17.657l-.707.707M16 12a4 4 0 11-8 0 4 4 0 018 0z"></path></svg>Alto Contraste</span>
          <div class="indicador" :class="{'bg-blue-600': altoContraste}"></div>
        </button>

        <button @click="toggleGrises" class="btn-accesibilidad" :class="{'activo': escalaGrises}">
          <span class="flex items-center gap-2"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20.354 15.354A9 9 0 018.646 3.646 9.003 9.003 0 0012 21a9.003 9.003 0 008.354-5.646z"></path></svg>Escala de Grises</span>
          <div class="indicador" :class="{'bg-blue-600': escalaGrises}"></div>
        </button>
      </div>

      <div class="flex flex-col gap-2 mt-2 pt-2 border-t border-gray-200 dark:border-gray-700">
        <span class="text-xs font-bold text-gray-500 uppercase">Daltonismo</span>
        <div class="grid grid-cols-3 gap-2">
          <button @click="setDaltonismo('protanopia')" class="btn-daltonico" :class="{'activo-dalt': modoDaltonismo === 'protanopia'}">
            Protanopia (Rojo)
          </button>
          <button @click="setDaltonismo('deuteranopia')" class="btn-daltonico" :class="{'activo-dalt': modoDaltonismo === 'deuteranopia'}">
            Deuteranopia (Verde)
          </button>
          <button @click="setDaltonismo('tritanopia')" class="btn-daltonico" :class="{'activo-dalt': modoDaltonismo === 'tritanopia'}">
            Tritanopia (Azul)
          </button>
        </div>
      </div>


      <div class="flex flex-col gap-2 mt-2 pt-2 border-t border-gray-200 dark:border-gray-700">
        <span class="text-xs font-bold text-gray-500 uppercase">Audio</span>
        <button @click="toggleNarrador" class="btn-accesibilidad" :class="{'activo-narrador': narradorActivo}">
          <span class="flex items-center gap-2"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.536 8.464a5 5 0 010 7.072m2.828-9.9a9 9 0 010 12.728M5.586 15H4a1 1 0 01-1-1v-4a1 1 0 011-1h1.586l4.707-4.707C10.923 3.663 12 4.109 12 5v14c0 .891-1.077 1.337-1.707.707L5.586 15z"></path></svg>Narrador (Click)</span>
          <span class="text-xs font-bold" v-if="narradorActivo">ON</span><span class="text-xs font-bold text-gray-400" v-else>OFF</span>
        </button>
      </div>


      <button
          @click="resetear"
          class="mt-2 text-xs text-red-600 hover:text-red-800 underline text-center w-full"
      >
        Restaurar todo
      </button>
    </div>

    <svg style="display: none;">
      <defs>
        <filter id="filter-protanopia">
          <feColorMatrix type="matrix" values="0.567, 0.433, 0, 0, 0  0.558, 0.442, 0, 0, 0  0, 0.242, 0.758, 0, 0  0, 0, 0, 1, 0"/>
        </filter>
        <filter id="filter-deuteranopia">
          <feColorMatrix type="matrix" values="0.625, 0.375, 0, 0, 0  0.7, 0.3, 0, 0, 0  0, 0.3, 0.7, 0, 0  0, 0, 0, 1, 0"/>
        </filter>
        <filter id="filter-tritanopia">
          <feColorMatrix type="matrix" values="0.95, 0.05, 0, 0, 0  0, 0.433, 0.567, 0, 0  0, 0.475, 0.525, 0, 0  0, 0, 0, 1, 0"/>
        </filter>
      </defs>
    </svg>

  </div>
</template>

<style scoped>
.animate-fade-in-up {
  animation: fadeInUp 0.3s ease-out;
}
@keyframes fadeInUp {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}


.btn-accesibilidad {
  @apply flex items-center justify-between w-full px-3 py-2 rounded-md transition-colors border bg-gray-50 border-transparent dark:bg-gray-700 dark:text-gray-200 hover:bg-gray-100 text-sm;
}
.btn-accesibilidad.activo {
  @apply bg-blue-100 text-blue-800 border-blue-300 dark:bg-blue-900 dark:text-blue-100 dark:border-blue-700;
}
.btn-accesibilidad.activo-narrador {
  @apply bg-green-100 text-green-800 border-green-300 dark:bg-green-900 dark:text-green-100 dark:border-green-700;
}
.indicador {
  @apply w-4 h-4 rounded-full border border-gray-400;
}


.btn-daltonico {
  @apply text-xs p-2 rounded border bg-gray-50 dark:bg-gray-700 hover:bg-gray-100 dark:hover:bg-gray-600 text-center transition-all;
}
.btn-daltonico.activo-dalt {
  @apply bg-purple-100 text-purple-800 border-purple-300 font-bold ring-2 ring-purple-200 dark:bg-purple-900 dark:text-purple-100 dark:border-purple-700;
}

/* Estilo para la barra de scroll del menú si es muy alto */
::-webkit-scrollbar {
  width: 6px;
}
::-webkit-scrollbar-thumb {
  background-color: rgba(156, 163, 175, 0.5);
  border-radius: 3px;
}
</style>