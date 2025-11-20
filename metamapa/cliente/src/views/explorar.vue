<template>
  <div class="bg-[#0f172a] min-h-screen flex justify-center">

    <div class="w-full max-w-2xl border-x border-slate-800 min-h-screen">

      <div class="sticky top-0 z-30 bg-[#0f172a]/80 backdrop-blur-md border-b border-slate-800 px-4 py-3">
        <h2 class="text-xl font-bold text-white cursor-pointer" @click="scrollTop">Explorar</h2>
      </div>

      <div v-if="usuario" class="border-b border-slate-800 p-4 flex gap-4">
        <div class="h-10 w-10 rounded-full bg-indigo-600 flex items-center justify-center text-white font-bold">
          {{ usuario.profile.given_name?.[0] || 'U' }}
        </div>
        <div class="flex-grow">
          <input
              @click="$router.push('/crear')"
              type="text"
              placeholder="¿Qué hecho histórico querés compartir?"
              class="w-full bg-transparent text-xl text-white placeholder-slate-500 border-none focus:ring-0 p-2"
          >
          <div class="flex justify-end mt-2">
            <button @click="$router.push('/crear')" class="bg-indigo-600 hover:bg-indigo-700 text-white font-bold py-1.5 px-4 rounded-full text-sm transition">
              Publicar
            </button>
          </div>
        </div>
      </div>

      <div v-if="cargando" class="p-8 flex justify-center">
        <div class="animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-indigo-500"></div>
      </div>

      <div v-else>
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

            <p class="text-slate-300 text-base mb-3 leading-normal">
              {{ hecho.titulo }} - {{ hecho.descripcion }}
            </p>

            <div v-if="hecho.latitud && hecho.longitud" class="mt-3 rounded-xl border border-slate-700 overflow-hidden bg-slate-800 h-48 relative">
              <div class="absolute inset-0 flex items-center justify-center text-slate-500 bg-slate-800">
                   <span class="text-sm flex items-center gap-2">
                      <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" /></svg>
                      Ubicación: {{ hecho.latitud.toFixed(4) }}, {{ hecho.longitud.toFixed(4) }}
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
          <button class="text-indigo-400 hover:text-indigo-300 text-sm">Mostrar más hechos</button>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import apiClient from '../api/axiosClient';
import { getUser } from '../auth/authService';

const hechos = ref([]);
const cargando = ref(true);
const usuario = ref(null);

const scrollTop = () => {
  window.scrollTo({ top: 0, behavior: 'smooth' });
};

const formatearFecha = (fecha) => {
  if (!fecha) return 'Reciente';
  return new Date(fecha).toLocaleDateString('es-AR', { year: 'numeric', month: 'short', day: 'numeric' });
};

onMounted(async () => {
  usuario.value = await getUser();
  try {
    // Usamos el endpoint del mapa porque trae todo lo necesario
    const res = await apiClient.get('/hechos/mapa');
    hechos.value = res.data; // Invertir si querés los más nuevos arriba: res.data.reverse()
  } catch (e) {
    console.error("Error cargando feed:", e);
  } finally {
    cargando.value = false;
  }
});
</script>