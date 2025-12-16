<template>
  <div class="bg-[#0f172a] min-h-screen flex justify-center relative">

    <div class="w-full max-w-2xl border-x border-slate-800 min-h-screen pb-20">

      <div class="sticky top-0 z-30 bg-[#0f172a]/95 backdrop-blur-md border-b border-slate-800 px-4 py-3 flex justify-between items-center">
        <h2 class="text-xl font-bold text-white cursor-pointer" @click="scrollTop">{{ tituloVista }}</h2>

        <div class="flex bg-slate-800 rounded-lg p-1 border border-slate-700">
          <button @click="buscar()"
                  class="bg-white hover:bg-slate-50 text-slate-600 hover:text-blue-600 font-medium py-1.5 px-3 rounded-lg border border-slate-300 shadow-sm transition-all text-sm flex items-center gap-2">
            <svg class="w-4 h-4 text-slate-500 hover:text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 4a1 1 0 011-1h16a1 1 0 011 1v2.586a1 1 0 01-.293.707l-6.414 6.414a1 1 0 00-.293.707V17l-4 4v-6.586a1 1 0 00-.293-.707L3.293 7.293A1 1 0 013 6.586V4z"></path></svg>
            <span class="hidden sm:inline">Filtrar</span>
          </button>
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
        <p>Viendo <strong>Colección Curada</strong>. Solo hechos validados por la colección.</p>
      </div>

      <div v-else class="p-4 bg-pink-900/20 border-b border-pink-500/30 text-pink-200 text-sm flex gap-2 items-center">
        <svg class="w-5 h-5 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path></svg>
        <p>Viendo <strong>Navegación Irrestricta</strong>. Mostrando todos los hechos disponibles.</p>
      </div>

      <div v-if="cargando" class="p-12 flex justify-center">
        <div class="animate-spin rounded-full h-10 w-10 border-t-2 border-b-2 border-indigo-500"></div>
      </div>

      <div v-else>
        <div v-if="hechos.length === 0" class="p-12 text-center text-slate-500 flex flex-col items-center">
          <svg class="w-12 h-12 mb-2 opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4"></path></svg>
          <p>No se encontraron hechos en esta vista.</p>
        </div>

        <article
            v-for="hecho in hechos"
            :key="hecho.id"
            class="p-5 border-b border-slate-800 hover:bg-slate-800/40 transition flex gap-4 group"
        >
          <div class="flex-shrink-0">
            <div class="h-12 w-12 rounded-full bg-slate-800 border border-slate-700 flex items-center justify-center text-slate-400 group-hover:border-indigo-500/50 group-hover:text-indigo-400 transition-colors">
              <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
              </svg>
            </div>
          </div>

          <div class="flex-grow min-w-0">

            <div class="flex items-center flex-wrap gap-2 mb-2 text-sm">
              <span v-if="hecho.anonimo" class="px-2 py-0.5 rounded-full text-[10px] uppercase font-bold bg-slate-700 text-slate-300 border border-slate-600">
                Anónimo
              </span>
              <span v-else-if="hecho.contribuyente" class="px-2 py-0.5 rounded-full text-[10px] uppercase font-bold bg-green-900/30 text-green-400 border border-green-800">
                Registrado
              </span>
              <span v-else class="px-2 py-0.5 rounded-full text-[10px] uppercase font-bold bg-blue-900/30 text-blue-400 border border-blue-800">
                {{ hecho.origen || 'Externo' }}
              </span>

              <span class="font-bold text-slate-200">{{ hecho.autor }}</span>
              <span class="text-slate-500">·</span>
              <span class="text-slate-500">{{ formatearFecha(hecho.fechaHecho) }}</span>
            </div>

            <h3 class="text-white font-bold text-lg leading-tight mb-2">
              {{ hecho.titulo || 'Hecho registrado sin título' }}
            </h3>

            <p class="text-slate-300 text-base mb-3 leading-relaxed whitespace-pre-line">
              {{ hecho.descripcion }}
            </p>

            <div v-if="hecho.ubicacion" class="flex items-center gap-1 text-xs text-indigo-400 mb-3 font-medium">
              <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
              {{ formatearUbicacion(hecho.ubicacion) }}
            </div>

            <div v-if="hecho.contenidosMultimedia && hecho.contenidosMultimedia.length > 0"
                 class="flex gap-2 overflow-x-auto pb-2 mb-2 scrollbar-thin scrollbar-thumb-slate-700 scrollbar-track-transparent">
              <div
                  v-for="media in hecho.contenidosMultimedia"
                  :key="media.id"
                  class="flex-shrink-0 h-40 w-64 rounded-lg overflow-hidden border border-slate-700 relative bg-black group/img cursor-zoom-in"
                  @click="abrirLightbox(construirUrlImagen(media))"
              >
                <div class="absolute inset-0 bg-black/0 group-hover/img:bg-black/10 transition-colors z-10"></div>
                <img
                    :src="construirUrlImagen(media)"
                    class="h-full w-full object-cover transition-transform duration-500 group-hover/img:scale-105"
                    alt="Evidencia multimedia"
                    @error="manejarErrorImagen"
                />
              </div>
            </div>

          </div>
        </article>

        <div class="p-8 text-center text-slate-600 text-sm">
          Fin de los resultados
        </div>
      </div>

    </div>

    <div v-if="imagenLightbox"
         class="fixed inset-0 z-[100] bg-black/95 backdrop-blur-sm flex items-center justify-center p-4 animate-fade-in"
         @click="cerrarLightbox">

      <button class="absolute top-5 right-5 text-white/70 hover:text-white bg-white/10 hover:bg-white/20 rounded-full p-2 transition z-20">
        <svg class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
      </button>

      <img :src="imagenLightbox"
           class="max-w-full max-h-[90vh] rounded-lg shadow-2xl object-contain cursor-default select-none"
           @click.stop />
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import apiClient from '../api/axiosClient';
import { useRoute , useRouter } from 'vue-router';


const config = window.config || {};

const route = useRoute();
const router = useRouter();
const handle = route.params.handle;
const hechos = ref([]);
const cargando = ref(true);
const tituloVista = ref('Explorar');
const modo = ref('CURADA');

const imagenLightbox = ref(null);

const scrollTop = () => {
  window.scrollTo({ top: 0, behavior: 'smooth' });
};

const buscar = () => {
  router.push(`/busqueda/${handle}`);
}

const formatearFecha = (fecha) => {
  if (!fecha) return 'Reciente';
  return new Date(fecha).toLocaleDateString('es-AR', { year: 'numeric', month: 'short', day: 'numeric' });
};

const formatearUbicacion = (u) => {
  if (!u) return 'Ubicación desconocida';
  const partes = [];
  if (u.localidad) partes.push(u.localidad);
  if (u.provincia) partes.push(u.provincia);
  if (u.pais) partes.push(u.pais);
  if (partes.length > 0) return partes.join(', ');
  if (u.latitud && u.longitud) return `${u.latitud.toFixed(4)}, ${u.longitud.toFixed(4)}`;
  return 'Ubicación sin definir';
};

const construirUrlImagen = (media) => {
  if (!media) return '';
  if (media.url && (media.url.startsWith('http') || media.url.startsWith('https'))) {
    return media.url;
  }
  if (media.id) {
    const baseUrl = config.API_URL || '/api';
    return `${baseUrl}/api/multimedia/${media.id}`;
  }
  return '';
};

const manejarErrorImagen = (e) => {
  e.target.style.display = 'none';
};

const abrirLightbox = (url) => {
  if(url) imagenLightbox.value = url;
};

const cerrarLightbox = () => {
  imagenLightbox.value = null;
};

const cargarHechos = async () => {
  cargando.value = true;
  try {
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

<style scoped>
.animate-fade-in { animation: fadeIn 0.2s ease-out; }
@keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
</style>
