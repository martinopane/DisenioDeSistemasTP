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
          Sé el primero en reportar un hecho o sincroniza las fuentes.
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
                <span v-if="hecho.contribuyente">
                   @{{ hecho.contribuyente.nombre }} {{ hecho.contribuyente.apellido }}
                </span>
                <span v-else>
                   @{{ hecho.origen }}
                </span>

                <span>·</span>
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

          <div v-if="hecho.contenidosMultimedia && hecho.contenidosMultimedia.length > 0" class="mt-3 px-4 pb-4">
            <div class="flex gap-2 overflow-x-auto pb-2 snap-x scrollbar-hide">
              <div v-for="media in hecho.contenidosMultimedia" :key="media.id"
                   class="relative flex-shrink-0 h-48 w-auto rounded-lg overflow-hidden border border-slate-200 shadow-sm cursor-zoom-in group snap-center"
                   @click="abrirLightbox(getUrlImagen(media.id))">
                <img
                    :src="getUrlImagen(media.id)"
                    class="h-full w-auto object-cover transition-transform duration-500 group-hover:scale-105"
                    loading="lazy"
                    alt="Evidencia"
                    @error="$event.target.src = 'https://via.placeholder.com/400x300?text=Error'"
                >
                <div class="absolute inset-0 bg-black/0 group-hover:bg-black/10 transition-colors flex items-center justify-center opacity-0 group-hover:opacity-100">
                  <svg class="w-8 h-8 text-white drop-shadow-lg" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0zM10 7v3m0 0v3m0-3h3m-3 0H7"></path></svg>
                </div>
              </div>
            </div>
          </div>

          <div class="p-3 border-t border-slate-100 flex justify-between items-center bg-slate-50/50">

            <div class="flex items-center gap-1 text-xs text-slate-500 hover:text-blue-600 cursor-pointer transition-colors group max-w-[75%]" title="Ver en mapa">
              <svg class="w-4 h-4 flex-shrink-0 text-slate-400 group-hover:text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
              <span class="font-medium text-slate-600">{{ formatearUbicacion(hecho.ubicacion) }}</span>
            </div>

            <div class="flex items-center gap-3">
              <button @click="abrirModalEliminacion(hecho)" class="text-xs font-medium text-red-500 hover:text-red-700 flex items-center gap-1 transition-colors">
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg>
                Eliminar
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div v-if="modalAbierto" class="fixed inset-0 z-[100] flex items-center justify-center p-4 bg-slate-900/50 backdrop-blur-sm transition-opacity">
      <div class="bg-white rounded-xl shadow-2xl w-full max-w-md p-6 transform transition-all scale-100">
        <h3 class="font-bold text-slate-800 mb-4">Solicitar Eliminación</h3>
        <p class="text-sm text-slate-600 mb-4">¿Por qué deseas eliminar el hecho: <br><strong>"{{ hechoParaEliminar?.titulo }}"</strong>?</p>
        <textarea v-model="motivoEliminacion" rows="3" class="w-full border border-slate-300 rounded-lg p-3 text-sm mb-4 focus:ring-2 focus:ring-blue-500 outline-none" placeholder="Escribe un motivo..."></textarea>
        <div class="flex justify-end gap-3">
          <button @click="cerrarModal" class="text-slate-500 text-sm px-4 py-2 hover:bg-slate-100 rounded-lg transition">Cancelar</button>
          <button @click="enviarSolicitudEliminacion" class="bg-red-600 text-white text-sm px-4 py-2 rounded-lg hover:bg-red-700 transition flex items-center gap-2" :disabled="enviandoSolicitud">
            <span v-if="enviandoSolicitud" class="w-3 h-3 border-2 border-white/30 border-t-white rounded-full animate-spin"></span>
            {{ enviandoSolicitud ? 'Enviando...' : 'Confirmar' }}
          </button>
        </div>
      </div>
    </div>

    <div v-if="imagenLightbox" class="fixed inset-0 z-[200] bg-black/95 flex items-center justify-center p-4 backdrop-blur-md animate-fade-in" @click="cerrarLightbox">
      <button class="absolute top-4 right-4 text-white/70 hover:text-white p-2 rounded-full hover:bg-white/10 transition">
        <svg class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
      </button>
      <img :src="imagenLightbox" class="max-w-full max-h-[90vh] rounded shadow-2xl object-contain cursor-default" @click.stop>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue';
import axiosClient from '../api/axiosClient';

const hechos = ref([]);
const cargando = ref(true);
const config = window.config || { API_URL: 'http://localhost:8080' };

// Variables Modal
const modalAbierto = ref(false);
const hechoParaEliminar = ref(null);
const motivoEliminacion = ref('');
const enviandoSolicitud = ref(false);

// Variables Lightbox
const imagenLightbox = ref(null);

const abrirLightbox = (url) => { imagenLightbox.value = url; };
const cerrarLightbox = () => { imagenLightbox.value = null; };

// Ordenamiento por fecha descendente
const hechosOrdenados = computed(() => {
  return [...hechos.value].sort((a, b) => {
    const dateA = a.fechaHecho ? new Date(a.fechaHecho) : new Date(0);
    const dateB = b.fechaHecho ? new Date(b.fechaHecho) : new Date(0);
    return dateB - dateA;
  });
});

// Cargar datos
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

// Lógica Modal
const abrirModalEliminacion = (hecho) => {
  hechoParaEliminar.value = hecho;
  motivoEliminacion.value = '';
  modalAbierto.value = true;
};
const cerrarModal = () => {
  modalAbierto.value = false;
  hechoParaEliminar.value = null;
};
const enviarSolicitudEliminacion = async () => {
  if (!motivoEliminacion.value.trim()) return alert("Por favor, escribe un motivo.");
  enviandoSolicitud.value = true;
  try {
    await axiosClient.post('/solicitudes', {
      id_hecho: String(hechoParaEliminar.value.id),
      descripcion: motivoEliminacion.value
    });
    alert("Solicitud enviada correctamente.");
    cerrarModal();
  } catch (e) {
    alert("Hubo un error al enviar la solicitud.");
  } finally {
    enviandoSolicitud.value = false;
  }
};

// --- HELPERS DE FORMATO ---

const getUrlImagen = (id) => `${config.API_URL}/api/multimedia/${id}`;

const formatearFecha = (fechaStr) => {
  if (!fechaStr) return '';
  try {
    // Fix zona horaria: Creamos la fecha usando los componentes locales
    const [anio, mes, dia] = fechaStr.split('-');
    const fecha = new Date(anio, mes - 1, dia);
    return new Intl.DateTimeFormat('es-AR', { day: 'numeric', month: 'short', year: 'numeric' }).format(fecha);
  } catch (e) { return fechaStr; }
};

// ESTA ES LA FUNCIÓN ORIGINAL QUE FUNCIONABA BIEN
const formatearUbicacion = (ubi) => {
  if (!ubi) return 'Sin ubicación';

  const partes = [];
  // Agregamos todas las partes disponibles
  if (ubi.localidad && ubi.localidad !== 'Desconocida') partes.push(ubi.localidad);
  if (ubi.provincia && ubi.provincia !== 'Desconocido') partes.push(ubi.provincia);
  if (ubi.pais && ubi.pais !== 'Desconocido') partes.push(ubi.pais);

  if (partes.length > 0) return partes.join(', ');

  // Fallback a coordenadas
  if (ubi.latitud && ubi.longitud) return `${ubi.latitud.toFixed(4)}, ${ubi.longitud.toFixed(4)}`;

  return 'Ubicación desconocida';
};

onMounted(cargarHechos);
</script>

<style scoped>
/* Animación suave para el lightbox */
.animate-fade-in {
  animation: fadeIn 0.2s ease-out;
}
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}
/* Ocultar scrollbar en galería */
.scrollbar-hide::-webkit-scrollbar {
  display: none;
}
.scrollbar-hide {
  -ms-overflow-style: none;
  scrollbar-width: none;
}
</style>