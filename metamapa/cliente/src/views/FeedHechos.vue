<template>
  <div class="min-h-screen bg-slate-100 py-8">
    <div class="max-w-2xl mx-auto px-4">

      <div class="mb-6 flex items-center justify-between">
        <h1 class="text-2xl font-bold text-slate-900">Últimos Sucesos</h1>
        <button @click="cargarHechos" class="text-blue-600 hover:text-blue-800 text-sm font-medium flex items-center gap-1 transition-colors">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"></path></svg>
          Actualizar
        </button>
      </div>

      <div v-if="cargando" class="flex flex-col items-center justify-center py-20">
        <div class="animate-spin rounded-full h-10 w-10 border-b-2 border-blue-600 mb-4"></div>
        <p class="text-slate-400 text-sm">Buscando reportes...</p>
      </div>

      <div v-else-if="hechosOrdenados.length === 0" class="bg-white rounded-xl shadow-sm border border-slate-200 p-10 text-center">
        <div class="inline-flex items-center justify-center w-16 h-16 rounded-full bg-slate-100 mb-4 text-slate-400">
          <svg class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"></path></svg>
        </div>
        <h3 class="text-lg font-medium text-slate-900">No hay sucesos reportados aún</h3>
        <p class="text-slate-500 mt-2 text-sm max-w-xs mx-auto">
          Sincronizá las fuentes desde el backend o sé el primero en reportar un hecho.
        </p>
      </div>

      <div v-else class="space-y-5">
        <div v-for="hecho in hechosOrdenados" :key="hecho.id" class="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden hover:shadow-md transition-shadow">

          <div class="p-4 flex gap-3">
            <div class="flex-shrink-0 h-10 w-10 rounded-full bg-gradient-to-br from-blue-500 to-indigo-600 flex items-center justify-center text-white font-bold shadow-sm">
              {{ hecho.titulo ? hecho.titulo.charAt(0).toUpperCase() : 'H' }}
            </div>

            <div class="flex-grow">
              <div class="flex items-baseline justify-between">
                <h3 class="font-bold text-slate-900 text-base leading-tight">{{ hecho.titulo }}</h3>
                <span class="text-xs text-slate-500 whitespace-nowrap ml-2">{{ formatearFecha(hecho.fechaHecho) }}</span>
              </div>
              <p class="text-slate-500 text-xs flex items-center gap-1 mt-0.5">
                <span>@{{ hecho.origen || 'colaborador' }}</span> ·
                <span class="bg-slate-100 text-slate-600 px-2 py-0.5 rounded-full text-[10px] font-semibold uppercase tracking-wide border border-slate-200">
                  {{ hecho.categoria?.nombre || hecho.categoriaNombre || 'General' }}
                </span>
              </p>
            </div>
          </div>

          <div class="px-4 pb-2">
            <p class="text-slate-800 text-sm leading-relaxed whitespace-pre-line">
              {{ hecho.descripcion || hecho.resumen || 'Sin descripción disponible.' }}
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
                    @error="$event.target.src = 'https://via.placeholder.com/400x300?text=Error+Imagen'"
                >
              </div>
            </div>
          </div>

          <div class="p-3 border-t border-slate-100 flex justify-between items-center bg-slate-50/50">
            <div class="flex items-center gap-1 text-xs text-slate-500 hover:text-blue-600 cursor-pointer transition-colors group" title="Ver en mapa">
              <svg class="w-4 h-4 text-slate-400 group-hover:text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
              <span class="font-medium">{{ formatearUbicacion(hecho.ubicacion) }}</span>
            </div>

            <div class="flex items-center gap-4 text-slate-400">
              <button class="hover:text-blue-500 flex items-center gap-1 group transition-colors">
                <svg class="w-4 h-4 group-hover:scale-110 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z"></path></svg>
              </button>
              <button class="hover:text-red-500 flex items-center gap-1 group transition-colors">
                <svg class="w-4 h-4 group-hover:scale-110 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"></path></svg>
              </button>

              <div class="h-4 w-px bg-slate-300 mx-1"></div>
              <button
                  @click="abrirModalEliminacion(hecho)"
                  class="text-xs font-medium text-red-500 hover:text-red-700 hover:underline transition-colors flex items-center gap-1"
                  title="Reportar para eliminar"
              >
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg>
                <span class="hidden sm:inline">Eliminar</span>
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div v-if="modalAbierto" class="fixed inset-0 z-50 flex items-center justify-center p-4 bg-slate-900/50 backdrop-blur-sm transition-opacity">
      <div class="bg-white rounded-xl shadow-2xl w-full max-w-md overflow-hidden transform transition-all scale-100">

        <div class="px-6 py-4 border-b border-slate-100 bg-slate-50 flex justify-between items-center">
          <h3 class="font-bold text-slate-800">Solicitar Eliminación</h3>
          <button @click="cerrarModal" class="text-slate-400 hover:text-slate-600 transition-colors">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
          </button>
        </div>

        <div class="p-6">
          <p class="text-sm text-slate-600 mb-4">
            Estás por solicitar la eliminación del hecho: <br>
            <span class="font-semibold text-slate-800">"{{ hechoParaEliminar?.titulo }}"</span>
          </p>

          <label class="block text-xs font-semibold text-slate-700 uppercase mb-1">Motivo de la solicitud</label>
          <textarea
              v-model="motivoEliminacion"
              rows="4"
              class="w-full rounded-lg border-slate-300 text-slate-800 text-sm focus:ring-blue-500 focus:border-blue-500 shadow-sm placeholder-slate-400 p-3 border bg-white"
              placeholder="Describe por qué este contenido debería ser eliminado (ej. información falsa, duplicado, ofensivo)..."
          ></textarea>
          <p v-if="errorModal" class="text-red-500 text-xs mt-2">{{ errorModal }}</p>
        </div>

        <div class="px-6 py-4 bg-slate-50 border-t border-slate-100 flex justify-end gap-3">
          <button
              @click="cerrarModal"
              class="px-4 py-2 text-sm font-medium text-slate-600 bg-white border border-slate-300 rounded-lg hover:bg-slate-50 hover:text-slate-800 transition-colors"
              :disabled="enviandoSolicitud"
          >
            Cancelar
          </button>
          <button
              @click="enviarSolicitudEliminacion"
              class="px-4 py-2 text-sm font-medium text-white bg-red-600 rounded-lg hover:bg-red-700 focus:ring-4 focus:ring-red-200 transition-colors flex items-center gap-2"
              :disabled="enviandoSolicitud"
          >
            <span v-if="enviandoSolicitud" class="w-4 h-4 border-2 border-white/30 border-t-white rounded-full animate-spin"></span>
            {{ enviandoSolicitud ? 'Enviando...' : 'Enviar Solicitud' }}
          </button>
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
const config = window.config || { API_URL: 'http://localhost:8080' };

// --- Variables para el Modal ---
const modalAbierto = ref(false);
const hechoParaEliminar = ref(null);
const motivoEliminacion = ref('');
const enviandoSolicitud = ref(false);
const errorModal = ref('');

// Ordenar por fecha
const hechosOrdenados = computed(() => {
  return [...hechos.value].sort((a, b) => {
    const dateA = a.fechaHecho ? new Date(a.fechaHecho) : new Date(0);
    const dateB = b.fechaHecho ? new Date(b.fechaHecho) : new Date(0);
    return dateB - dateA;
  });
});

const cargarHechos = async () => {
  cargando.value = true;
  try {
    const response = await axiosClient.get('/hechos');
    hechos.value = Array.isArray(response.data) ? response.data : [];
  } catch (error) {
    console.error("Error cargando feed:", error);
    hechos.value = [];
  } finally {
    cargando.value = false;
  }
};

// --- Funciones del Modal ---

const abrirModalEliminacion = (hecho) => {
  hechoParaEliminar.value = hecho;
  motivoEliminacion.value = '';
  errorModal.value = '';
  modalAbierto.value = true;
};

const cerrarModal = () => {
  modalAbierto.value = false;
  hechoParaEliminar.value = null;
  motivoEliminacion.value = '';
};

const enviarSolicitudEliminacion = async () => {
  if (!motivoEliminacion.value.trim()) {
    errorModal.value = "Por favor, escribe un motivo para continuar.";
    return;
  }

  enviandoSolicitud.value = true;
  errorModal.value = '';

  try {
    await axiosClient.post('/solicitudes', {
      id_hecho: String(hechoParaEliminar.value.id),
      descripcion: motivoEliminacion.value
    });

    alert("Solicitud enviada correctamente.");
    cerrarModal();
  } catch (error) {
    console.error("Error al enviar solicitud:", error);
    errorModal.value = "Error al conectar con el servidor. Inténtalo de nuevo.";
  } finally {
    enviandoSolicitud.value = false;
  }
};

// --- Helpers Visuales ---

const getUrlImagen = (idMedia) => {
  return `${config.API_URL}/api/multimedia/${idMedia}`;
};

const formatearFecha = (fechaStr) => {
  if (!fechaStr) return '';
  try {
    const fecha = new Date(fechaStr);
    return new Intl.DateTimeFormat('es-AR', {
      day: 'numeric', month: 'short', hour: '2-digit', minute:'2-digit'
    }).format(fecha);
  } catch (e) { return fechaStr; }
};

const formatearUbicacion = (ubi) => {
  if (!ubi) return 'Sin ubicación';
  const partes = [];
  if (ubi.localidad && ubi.localidad !== 'Desconocida') partes.push(ubi.localidad);
  if (ubi.provincia && ubi.provincia !== 'Desconocido') partes.push(ubi.provincia);
  if (ubi.pais && ubi.pais !== 'Desconocido') partes.push(ubi.pais);

  if (partes.length > 0) return partes.join(', ');
  if (ubi.latitud && ubi.longitud) return `${ubi.latitud.toFixed(4)}, ${ubi.longitud.toFixed(4)}`;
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