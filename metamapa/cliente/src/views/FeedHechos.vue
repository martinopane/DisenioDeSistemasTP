<template>
  <div class="min-h-screen bg-slate-100 py-8">
    <div class="max-w-2xl mx-auto px-4">

      <div class="mb-6 flex items-center justify-between">
        <h1 class="text-2xl font-bold text-slate-900">Últimos Sucesos</h1>
        <button @click="cargarHechos" class="text-blue-600 hover:text-blue-800 text-sm font-medium flex items-center gap-1">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"></path></svg>
          Actualizar
        </button>
      </div>

      <div v-if="cargando" class="flex justify-center py-10">
        <div class="animate-spin rounded-full h-10 w-10 border-b-2 border-blue-600"></div>
      </div>

      <div v-else class="space-y-5">

        <div v-for="hecho in hechosOrdenados" :key="hecho.id" class="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden hover:shadow-md transition-shadow">

          <div class="p-4 flex gap-3">
            <div class="flex-shrink-0 h-10 w-10 rounded-full bg-gradient-to-br from-blue-500 to-indigo-600 flex items-center justify-center text-white font-bold shadow-sm">
              {{ hecho.titulo.charAt(0).toUpperCase() }}
            </div>

            <div class="flex-grow">
              <div class="flex items-baseline justify-between">
                <h3 class="font-bold text-slate-900 text-base">{{ hecho.titulo }}</h3>
                <span class="text-xs text-slate-500">{{ formatearFecha(hecho.fechaHecho) }}</span>
              </div>
              <p class="text-slate-500 text-xs flex items-center gap-1">
                <span>@colaborador</span> ·
                <span class="bg-slate-100 text-slate-600 px-2 py-0.5 rounded-full text-[10px] font-semibold uppercase tracking-wide border border-slate-200">
                            {{ hecho.categoria?.nombre || hecho.categoriaNombre || 'General' }}
                        </span>
              </p>
            </div>
          </div>

          <div class="px-4 pb-2">
            <p class="text-slate-800 text-sm leading-relaxed whitespace-pre-line">
              {{ hecho.descripcion || hecho.resumen }}
            </p>
          </div>

          <div v-if="hecho.contenidosMultimedia && hecho.contenidosMultimedia.length > 0" class="mt-3 border-t border-slate-100">
            <div :class="gridClass(hecho.contenidosMultimedia.length)">
              <div v-for="media in hecho.contenidosMultimedia" :key="media.id" class="relative aspect-video bg-slate-50 overflow-hidden border-r border-b border-slate-100 last:border-0">
                <img
                    :src="getUrlImagen(media.id)"
                    class="w-full h-full object-cover hover:scale-105 transition-transform duration-500 cursor-pointer"
                    loading="lazy"
                    alt="Evidencia"
                >
              </div>
            </div>
          </div>

          <div class="p-3 border-t border-slate-100 flex justify-between items-center bg-slate-50/50">

            <div class="flex items-center gap-1 text-xs text-slate-500 hover:text-blue-600 cursor-pointer transition-colors" title="Ver en mapa">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>

              <span v-if="hecho.ubicacion">
                 {{ formatearUbicacion(hecho.ubicacion) }}
              </span>
              <span v-else>Ubicación no disponible</span>

            </div>

            <div class="flex gap-4 text-slate-400">
              <button class="hover:text-blue-500 flex items-center gap-1 group">
                <svg class="w-4 h-4 group-hover:scale-110 transition" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z"></path></svg>
              </button>
              <button class="hover:text-red-500 flex items-center gap-1 group">
                <svg class="w-4 h-4 group-hover:scale-110 transition" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"></path></svg>
              </button>
            </div>
          </div>

        </div>

        <div v-if="hechosOrdenados.length === 0" class="text-center py-12">
          <p class="text-slate-500">No hay sucesos reportados aún.</p>
        </div>

      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue';
import axiosClient from '../api/axiosClient';

const hechos = ref([]);
const cargando = ref(true);
const config = window.config || { API_URL: 'http://localhost:8080' }; // Fallback

const hechosOrdenados = computed(() => {
  // Ordenar por fecha más reciente primero
  return [...hechos.value].sort((a, b) => new Date(b.fechaHecho) - new Date(a.fechaHecho));
});

const cargarHechos = async () => {
  cargando.value = true;
  try {

    const response = await axiosClient.get('/hechos');
    hechos.value = response.data;
  } catch (error) {
    console.error("Error cargando feed:", error);
  } finally {
    cargando.value = false;
  }
};

const getUrlImagen = (idMedia) => {
  // Construye la URL directa al endpoint de imagen del backend
  // Ajusta '/api/multimedia/' si tu ruta en Java es distinta
  return `${config.API_URL}/api/multimedia/${idMedia}`;
};

const formatearFecha = (fechaStr) => {
  if (!fechaStr) return '';
  const fecha = new Date(fechaStr);
  return new Intl.DateTimeFormat('es-AR', { day: 'numeric', month: 'short', hour: '2-digit', minute:'2-digit' }).format(fecha);
};

const formatearUbicacion = (ubi) => {

  if (!ubi) return 'Sin ubicación';


  const partes = [];

  if (ubi.localidad && ubi.localidad !== 'Desconocida') partes.push(ubi.localidad);


  if (ubi.provincia && ubi.provincia !== 'Desconocido') partes.push(ubi.provincia);


  if (ubi.pais && ubi.pais !== 'Desconocido') partes.push(ubi.pais);


  if (partes.length > 0) {
    return partes.join(', ');
  }

  if (ubi.latitud && ubi.longitud) {
    return `${ubi.latitud.toFixed(4)}, ${ubi.longitud.toFixed(4)}`;
  }

  return 'Ubicación desconocida';
};

const gridClass = (count) => {
  if (count === 1) return 'grid grid-cols-1';
  if (count === 2) return 'grid grid-cols-2';
  return 'grid grid-cols-2 md:grid-cols-3';
};

onMounted(() => {
  cargarHechos();
});
</script>