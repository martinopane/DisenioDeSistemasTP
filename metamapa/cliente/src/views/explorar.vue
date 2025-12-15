{
type: existing file
fileName: dds-2025-tpa-metamapa/metamapa/cliente/src/views/explorar.vue
content:
<template>
  <div class="bg-[#0f172a] min-h-screen flex justify-center">

    <div class="w-full max-w-2xl border-x border-slate-800 min-h-screen">

      <div class="sticky top-0 z-30 bg-[#0f172a]/95 backdrop-blur-md border-b border-slate-800 px-4 py-3 flex justify-between items-center">
        <h2 class="text-xl font-bold text-white cursor-pointer" @click="scrollTop">{{ tituloVista }}</h2>

        <div class="flex bg-slate-800 rounded-lg p-1 border border-slate-700">
          <button
              @click="cambiarModo('CURADA')"
              :class="[
              'px-3 py-1.5 text-xs font-bold rounded-md transition-all',
              modo === 'CURADA'
                ? 'bg-indigo-600 text-white shadow-sm'
                : 'text-slate-400 hover:text-slate-200'
            ]"
          >
            Curada
          </button>
          <button
              @click="cambiarModo('IRRESTRICTA')"
              :class="[
              'px-3 py-1.5 text-xs font-bold rounded-md transition-all',
              modo === 'IRRESTRICTA'
                ? 'bg-pink-600 text-white shadow-sm'
                : 'text-slate-400 hover:text-slate-200'
            ]"
          >
            Irrestricta
          </button>
        </div>
      </div>

      <div v-if="modo === 'CURADA'" class="p-4 bg-indigo-900/20 border-b border-indigo-500/30 text-indigo-200 text-sm flex gap-2 items-center">
        <svg class="w-5 h-5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
        <p>Viendo <strong>Colección Curada</strong>. Solo hechos que cumplen estrictamente los criterios definidos.</p>
      </div>

      <div v-else class="p-4 bg-pink-900/20 border-b border-pink-500/30 text-pink-200 text-sm flex gap-2 items-center">
        <svg class="w-5 h-5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path></svg>
        <p>Viendo <strong>Navegación Irrestricta</strong>. Mostrando todos los hechos disponibles sin filtrar.</p>
      </div>

      <div v-if="cargando" class="p-8 flex justify-center">
        <div class="animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-indigo-500"></div>
      </div>

      <div v-else>
        <div v-if="hechos.length === 0" class="p-8 text-center text-slate-500">
          No se encontraron hechos para mostrar en modo {{ modo.toLowerCase() }}.
        </div>

        <article
            v-for="hecho in hechos"
            :key="hecho.id"
            class="p-4 border-b border-slate-800 hover:bg-slate-900/50 transition cursor-pointer flex gap-4"
        >
          <div class="flex-shrink-0">
            <div class="h-10 w-10 rounded-full bg-slate-700 flex items-center justify-center text-slate-300">
              <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </div>
          </div>

          <div class="flex-grow">
            <div class="flex items-center gap-2 mb-1">
              <span class="font-bold text-white text-base">{{ hecho.autor || 'Colaborador' }}</span>
              <span class="text-slate-500 text-sm">@{{ hecho.fuente || 'comunidad' }}</span>
              <span class="text-slate-500 text-sm">·</span>
              <span class="text-slate-500 text-sm">{{ formatearFecha(hecho.fechaHecho) }}</span>
            </div>

            <h3 v-if="hecho.titulo" class="text-white font-semibold text-lg mb-1">{{ hecho.titulo }}</h3>

            <p class="text-slate-300 text-base mb-3 leading-normal">
              {{ hecho.descripcion }}
            </p>

            <div v-if="hecho.ubicacion" class="mt-3 rounded-xl border border-slate-700 overflow-hidden bg-slate-800 h-48 relative">
              <div class="absolute inset-0 flex items-center justify-center text-slate-500 bg-slate-800">
                   <span class="text-sm flex items-center gap-2">
                      <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" /></svg>
                      Ubicación: {{ hecho.ubicacion.latitud }}, {{ hecho.ubicacion.longitud }}
                   </span>
              </div>
            </div>

            <div class="flex justify-between mt-3 text-slate-500 max-w-md">
              <button class="flex items-center gap-2 hover:text-indigo-400 transition group">
                <svg class="h-5 w-5 group-hover:bg-indigo-500/10 rounded-full p-0.5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" /></svg>
                <span class="text-xs">Ver en Mapa</span>
              </button>
            </div>
          </div>
        </article>

        <div class="p-6 text-center border-b border-slate-800">
          <button class="text-indigo-400 hover:text-indigo-300 text-sm">Fin de los resultados</button>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue';
import apiClient from '../api/axiosClient';
import { userStore } from '../stores/userStore';
import { useRoute } from 'vue-router';

const route = useRoute();
const handle = route.params.handle
const hechos = ref([]);
const cargando = ref(true);
const tituloVista = ref('Explorar');
const modo = ref('CURADA'); // Estado del modo de navegación

const scrollTop = () => {
  window.scrollTo({ top: 0, behavior: 'smooth' });
};

const formatearFecha = (fecha) => {
  if (!fecha) return 'Reciente';
  return new Date(fecha).toLocaleDateString('es-AR', { year: 'numeric', month: 'short', day: 'numeric' });
};

const cargarHechos = async () => {
  cargando.value = true;
  try {
    // Se pasa el parámetro 'modo' a la API
    const res = await apiClient.get(`/colecciones/${handle}/hechos`, {
      params: { modo: modo.value }
    });
    hechos.value = res.data;
  } catch (e) {
    console.error("Error cargando hechos:", e);
  } finally {
    cargando.value = false;
  }
};

const cambiarModo = (nuevoModo) => {
  if (modo.value !== nuevoModo) {
    modo.value = nuevoModo;
    cargarHechos();
  }
};

onMounted(async () => {
  tituloVista.value = `Colección: ${handle}`;
  await cargarHechos();
});
</script>
}