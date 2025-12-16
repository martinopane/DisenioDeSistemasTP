<template>
  <div class="min-h-screen bg-slate-100 py-8 relative">
    <div class="max-w-2xl mx-auto px-4">

      <div class="mb-6 flex flex-col sm:flex-row sm:items-center justify-between gap-4 sm:gap-0">
        <div>
          <h1 class="text-2xl font-bold text-slate-900">Últimos Sucesos</h1>
          <p class="text-xs text-slate-500 font-medium mt-1">
            Mostrando {{ hechos.length }} sucesos
          </p>
        </div>

        <div class="flex items-center gap-2 md:gap-4">
          <div class="relative">
            <select v-model="filtroOrden" @change="cambiarOrden"
                    class="appearance-none bg-white border border-slate-300 text-slate-700 text-sm font-medium py-1.5 pl-3 pr-8 rounded-lg shadow-sm focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-blue-500 cursor-pointer transition-all hover:bg-slate-50">
              <option value="fecha_desc">📅 Más Nuevos</option>
              <option value="antiguos">🗓️ Más Antiguos</option>
              <option value="titulo_asc">🔤 Título (A-Z)</option>
              <option value="titulo_desc">🔠 Título (Z-A)</option>
            </select>
            <div class="pointer-events-none absolute inset-y-0 right-0 flex items-center px-2 text-slate-500">
              <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path></svg>
            </div>
          </div>

          <button @click="$router.push('/busqueda')"
                  class="bg-white hover:bg-slate-50 text-slate-600 hover:text-blue-600 font-medium py-1.5 px-3 rounded-lg border border-slate-300 shadow-sm transition-all text-sm flex items-center gap-2">
            <svg class="w-4 h-4 text-slate-500 hover:text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 4a1 1 0 011-1h16a1 1 0 011 1v2.586a1 1 0 01-.293.707l-6.414 6.414a1 1 0 00-.293.707V17l-4 4v-6.586a1 1 0 00-.293-.707L3.293 7.293A1 1 0 013 6.586V4z"></path></svg>
            <span class="hidden sm:inline">Filtrar</span>
          </button>

          <button @click="recargarTodo" class="text-blue-600 hover:text-blue-800 text-sm font-medium flex items-center gap-1 transition-colors p-2 hover:bg-blue-50 rounded-lg" title="Recargar">
            <svg class="w-4 h-4" :class="{'animate-spin': cargando && hechos.length === 0}" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"></path></svg>
          </button>
        </div>
      </div>

      <div v-if="cargando && hechos.length === 0" class="flex flex-col items-center justify-center py-20">
        <div class="animate-spin rounded-full h-10 w-10 border-b-2 border-blue-600 mb-4"></div>
        <p class="text-slate-400 text-sm">Cargando sucesos...</p>
      </div>

      <div v-else-if="hechos.length === 0 && !cargando" class="bg-white rounded-xl shadow-sm border border-slate-200 p-10 text-center">
        <div class="inline-flex items-center justify-center w-16 h-16 rounded-full bg-slate-100 mb-4 text-slate-400">
          <svg class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"></path></svg>
        </div>
        <h3 class="text-lg font-medium text-slate-900">No hay sucesos reportados aún</h3>
        <p class="text-slate-500 mt-2 text-sm max-w-xs mx-auto">
          Sé el primero en reportar un hecho o sincroniza las fuentes.
        </p>
      </div>

      <div v-else class="space-y-5">
        <div v-for="hecho in hechos" :key="hecho.id" class="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden hover:shadow-md transition-shadow">

          <div class="p-4 flex gap-3">
            <div class="flex-shrink-0 h-10 w-10 rounded-full bg-gradient-to-br from-blue-500 to-indigo-600 flex items-center justify-center text-white font-bold shadow-sm">
              {{ hecho.titulo ? hecho.titulo.charAt(0).toUpperCase() : 'H' }}
            </div>
            <div class="flex-grow">
              <div class="flex flex-col sm:flex-row sm:items-baseline sm:justify-between">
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
                  {{ hecho.categoria?.nombre || 'General' }}
                </span>
              </p>
            </div>
          </div>

          <div class="px-4 pb-2">
            <p class="text-slate-800 text-sm leading-relaxed whitespace-pre-line line-clamp-3">
              {{ hecho.descripcion }}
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
              </div>
            </div>
          </div>

          <div class="p-3 border-t border-slate-100 flex flex-col sm:flex-row justify-between items-start sm:items-center gap-3 sm:gap-0 bg-slate-50/50">
            <div class="flex items-center gap-1 text-xs text-slate-500 hover:text-blue-600 cursor-pointer transition-colors group w-full sm:max-w-[65%]" title="Ver en mapa">
              <svg class="w-4 h-4 flex-shrink-0 text-slate-400 group-hover:text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
              <span class="font-medium text-slate-600 truncate">{{ formatearUbicacion(hecho.ubicacion) }}</span>
            </div>

            <div v-if="userStore.isAdmin">
              <button @click="pedirConfirmacionEliminacion(hecho.id)"
                      class="text-xs font-bold text-white bg-red-600 hover:bg-red-700 px-3 py-1.5 rounded shadow-sm transition-all flex items-center gap-1 active:scale-95">
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg>
                ELIMINAR
              </button>
            </div>
            <div v-else>
              <button @click="abrirModalEliminacion(hecho)"
                      class="text-xs font-medium text-red-500 w-full sm:w-auto justify-center sm:justify-start hover:text-red-700 hover:bg-red-50 px-2 py-1 rounded transition-colors flex items-center gap-1">
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg>
                Solicitar Baja
              </button>
            </div>
          </div>
        </div>
      </div>

      <div class="py-8 text-center" v-if="hechos.length > 0">
        <div v-if="cargando" class="flex justify-center items-center gap-2 text-blue-600">
          <div class="animate-spin rounded-full h-5 w-5 border-2 border-blue-500 border-t-transparent"></div>
          <span class="text-sm font-medium">Cargando más sucesos...</span>
        </div>
        <button v-else-if="hayMasDatos" @click="cargarMas" class="bg-white hover:bg-slate-50 text-slate-700 font-semibold py-2 px-6 rounded-full border border-slate-300 shadow-sm transition-all transform active:scale-95 text-sm flex items-center gap-2 mx-auto">
          ⬇️ Ver más hechos anteriores
        </button>
        <div v-else class="text-slate-400 text-xs uppercase tracking-wider font-bold mt-4">
          — Fin de los reportes —
        </div>
      </div>

    </div>

    <div v-if="modalLoginVisible" class="fixed inset-0 z-[150] flex items-center justify-center p-4 bg-slate-900/60 backdrop-blur-sm transition-opacity animate-fade-in">
      <div class="bg-white rounded-xl shadow-2xl w-full max-w-sm p-6 text-center transform transition-all scale-100">
        <div class="mx-auto flex items-center justify-center h-12 w-12 rounded-full bg-blue-100 mb-4">
          <svg class="h-6 w-6 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" /></svg>
        </div>
        <h3 class="text-lg font-bold text-slate-900 mb-2">Inicia Sesión</h3>
        <p class="text-sm text-slate-500 mb-6 leading-relaxed">
          Para realizar acciones como solicitar la baja de un suceso, necesitas tener una cuenta activa.
        </p>
        <div class="flex flex-col sm:flex-row gap-3 justify-center">
          <button @click="modalLoginVisible = false" class="px-4 py-2 text-slate-600 bg-slate-100 hover:bg-slate-200 rounded-lg text-sm font-medium transition-colors">Cancelar</button>
          <button @click="irALogin" class="px-4 py-2 text-white bg-blue-600 hover:bg-blue-700 rounded-lg text-sm font-medium transition-colors shadow-sm flex items-center justify-center gap-2">
            Ir a Conectarse
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 5l7 7m0 0l-7 7m7-7H3"></path></svg>
          </button>
        </div>
      </div>
    </div>

    <div v-if="modalAbierto" class="fixed inset-0 z-[100] flex items-center justify-center p-4 bg-slate-900/50 backdrop-blur-sm transition-opacity">
      <div class="bg-white rounded-xl shadow-2xl w-full max-w-md p-6 transform transition-all scale-100">
        <h3 class="font-bold text-slate-800 mb-4 text-lg">Solicitar Eliminación</h3>
        <p class="text-sm text-slate-600 mb-4">
          ¿Por qué deseas eliminar este reporte? <br>
          <span class="font-semibold text-slate-800">"{{ hechoParaEliminar?.titulo }}"</span>
        </p>
        <textarea v-model="motivoEliminacion" rows="3"
                  class="w-full border border-slate-300 rounded-lg p-3 text-sm mb-4 focus:ring-2 focus:ring-blue-500 outline-none resize-none text-slate-900 bg-white"
                  placeholder="Ej: Es información falsa, ofensiva o duplicada..."></textarea>
        <div class="flex justify-end gap-3">
          <button @click="cerrarModal" class="text-slate-500 text-sm px-4 py-2 hover:bg-slate-100 rounded-lg transition font-medium">Cancelar</button>
          <button @click="enviarSolicitudEliminacion"
                  class="bg-red-600 text-white text-sm px-4 py-2 rounded-lg hover:bg-red-700 transition flex items-center gap-2 font-medium shadow-sm hover:shadow"
                  :disabled="enviandoSolicitud">
            <span v-if="enviandoSolicitud" class="w-3 h-3 border-2 border-white/30 border-t-white rounded-full animate-spin"></span>
            {{ enviandoSolicitud ? 'Enviando...' : 'Confirmar Solicitud' }}
          </button>
        </div>
      </div>
    </div>

    <div v-if="modalConfirmacionEliminar" class="fixed inset-0 z-[150] flex items-center justify-center p-4 bg-slate-900/60 backdrop-blur-sm transition-opacity animate-fade-in">
      <div class="bg-white rounded-xl shadow-2xl w-full max-w-sm p-6 text-center transform transition-all scale-100 border border-slate-200">
        <div class="mx-auto flex items-center justify-center h-12 w-12 rounded-full bg-red-100 mb-4">
          <svg class="h-6 w-6 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg>
        </div>
        <h3 class="text-lg font-bold text-slate-900 mb-2">¿Eliminar definitivamente?</h3>
        <p class="text-sm text-slate-500 mb-4 leading-relaxed">
          Esta acción eliminará el hecho de forma permanente.
        </p>

        <div class="mb-4 text-left">
          <label class="block text-xs font-bold text-slate-700 mb-1">Motivo de la eliminación (Para el usuario):</label>
          <textarea v-model="motivoEliminacionAdmin" rows="2"
                    class="w-full border border-slate-300 rounded p-2 text-sm text-slate-800 focus:ring-2 focus:ring-red-500 outline-none"
                    placeholder="Ej: Contenido inapropiado..."></textarea>
        </div>
        <div class="flex flex-col sm:flex-row gap-3 justify-center">
          <button @click="cerrarModalConfirmacion" class="px-4 py-2 text-slate-600 bg-slate-100 hover:bg-slate-200 rounded-lg text-sm font-medium transition-colors">Cancelar</button>
          <button @click="confirmarEliminacionDirecta" class="px-4 py-2 text-white bg-red-600 hover:bg-red-700 rounded-lg text-sm font-medium transition-colors shadow-sm flex items-center justify-center gap-2">
            Sí, Eliminar
          </button>
        </div>
      </div>
    </div>
    <div v-if="imagenLightbox" class="fixed inset-0 z-[200] bg-black/95 flex items-center justify-center p-4 backdrop-blur-md animate-fade-in" @click="cerrarLightbox">
      <button class="absolute top-4 right-4 text-white/70 hover:text-white p-2 rounded-full hover:bg-white/10 transition">✕</button>
      <img :src="imagenLightbox" class="max-w-full max-h-[90vh] rounded shadow-2xl object-contain cursor-default" @click.stop>
    </div>

    <Transition
        enter-active-class="transform ease-out duration-300 transition"
        enter-from-class="translate-y-2 opacity-0 sm:translate-y-0 sm:translate-x-2"
        enter-to-class="translate-y-0 opacity-100 sm:translate-x-0"
        leave-active-class="transition ease-in duration-100"
        leave-from-class="opacity-100"
        leave-to-class="opacity-0"
    >
      <div v-if="toast.visible"
           class="fixed bottom-6 right-6 z-[300] bg-white border-l-4 rounded-lg shadow-2xl p-4 flex items-center gap-4 max-w-sm animate-slide-up"
           :class="toast.tipo === 'error' ? 'border-red-500' : 'border-green-500'">

        <div class="flex-shrink-0 rounded-full p-2"
             :class="toast.tipo === 'error' ? 'bg-red-100' : 'bg-green-100'">

          <svg v-if="toast.tipo !== 'error'" class="w-6 h-6 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path></svg>

          <svg v-else class="w-6 h-6 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path></svg>
        </div>

        <div>
          <h4 class="font-bold text-slate-900 text-sm">
            {{ toast.tipo === 'error' ? '¡Error!' : '¡Éxito!' }}
          </h4>
          <p class="text-slate-600 text-xs mt-0.5 leading-snug">{{ toast.mensaje }}</p>
        </div>

        <button @click="toast.visible = false" class="ml-auto text-slate-400 hover:text-slate-600">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
        </button>
      </div>
    </Transition>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axiosClient from '../api/axiosClient';
import axiosAdmin from '../api/axiosAdmin';
import { userStore } from '../stores/userStore';
import { useRouter } from 'vue-router';

const router = useRouter();
const config = window.config;
const LIMITE_POR_PAGINA = 20;

const hechos = ref([]);
const cargando = ref(false);
const paginaActual = ref(1);
const hayMasDatos = ref(true);
const filtroOrden = ref('fecha_desc');

// Modales normales
const modalAbierto = ref(false);
const modalLoginVisible = ref(false);
const hechoParaEliminar = ref(null);
const motivoEliminacion = ref('');
const enviandoSolicitud = ref(false);

// Variables para modal confirmación admin
const modalConfirmacionEliminar = ref(false);
const idParaEliminarDirecto = ref(null);
const motivoEliminacionAdmin = ref('');

const toast = ref({ visible: false, mensaje: '', tipo: 'success' });
const imagenLightbox = ref(null);

const mostrarNotificacion = (mensaje, tipo = 'success') => {
  toast.value = { visible: true, mensaje, tipo };
  setTimeout(() => {
    toast.value.visible = false;
  }, 4000);
};

const cargarPagina = async () => {
  if (cargando.value) return;
  cargando.value = true;

  try {
    const { data } = await axiosClient.get(`/hechos?page=${paginaActual.value}&limit=${LIMITE_POR_PAGINA}&sort=${filtroOrden.value}`);

    if (data.length < LIMITE_POR_PAGINA) hayMasDatos.value = false;

    if (paginaActual.value === 1) hechos.value = data;
    else hechos.value.push(...data);

  } catch (error) {
    console.error("Error cargando feed:", error);
  } finally {
    cargando.value = false;
  }
};

const cargarMas = () => { paginaActual.value++; cargarPagina(); };

const recargarTodo = () => {
  hechos.value = [];
  paginaActual.value = 1;
  hayMasDatos.value = true;
  cargarPagina();
};

const cambiarOrden = () => {
  recargarTodo();
};

const abrirModalEliminacion = (hecho) => {
  if (!userStore.isAuthenticated) {
    modalLoginVisible.value = true;
    return;
  }
  hechoParaEliminar.value = hecho;
  motivoEliminacion.value = '';
  modalAbierto.value = true;
};

const irALogin = () => { router.push('/login'); };

const cerrarModal = () => {
  modalAbierto.value = false;
  hechoParaEliminar.value = null;
};

// --- FUNCIÓN CONFIRMACIÓN ADMIN ---
const pedirConfirmacionEliminacion = (id) => {
  idParaEliminarDirecto.value = id;
  motivoEliminacionAdmin.value = ''; // Limpiar motivo
  modalConfirmacionEliminar.value = true;
};

const cerrarModalConfirmacion = () => {
  modalConfirmacionEliminar.value = false;
  idParaEliminarDirecto.value = null;
};

const confirmarEliminacionDirecta = async () => {
  if (!idParaEliminarDirecto.value) return;

  try {
    // Usamos POST para enviar el motivo
    await axiosAdmin.post(`/admin/hechos/${idParaEliminarDirecto.value}/eliminar`, {
      motivo: motivoEliminacionAdmin.value
    });

    // Eliminamos del array local para que desaparezca al instante
    hechos.value = hechos.value.filter(h => h.id !== idParaEliminarDirecto.value);
    mostrarNotificacion("Hecho eliminado correctamente (Admin)", 'success');

  } catch (e) {
    console.error(e);
    mostrarNotificacion("Error al eliminar el hecho", 'error');
  } finally {
    cerrarModalConfirmacion();
  }
};
// ----------------------------------

const enviarSolicitudEliminacion = async () => {
  if (!motivoEliminacion.value.trim()) return alert("Por favor, escribe un motivo.");

  enviandoSolicitud.value = true;
  try {
    const response = await axiosClient.post('/solicitudes', {
      id_hecho: String(hechoParaEliminar.value.id),
      descripcion: motivoEliminacion.value
    });

    cerrarModal();

    if (response.data && response.data.estado === 'SPAM') {
      mostrarNotificacion("El sistema ha rechazado la solicitud automáticamente por detectar contenido sospechoso (SPAM).", 'error');
    } else {
      mostrarNotificacion("La solicitud ha sido recibida correctamente y será revisada por un administrador.", 'success');
    }

  } catch (e) {
    console.error(e);
    alert("Hubo un error al enviar la solicitud.");
  } finally {
    enviandoSolicitud.value = false;
  }
};

const abrirLightbox = (url) => { imagenLightbox.value = url; };
const cerrarLightbox = () => { imagenLightbox.value = null; };
const getUrlImagen = (id) => `${config.API_URL}/api/multimedia/${id}`;

const formatearFecha = (fecha) => {
  if (!fecha) return '';
  if (Array.isArray(fecha)) {
    const [anio, mes, dia] = fecha;
    return `${String(dia).padStart(2, '0')}/${String(mes).padStart(2, '0')}/${anio}`;
  }
  if (typeof fecha === 'string') {
    const simpleDate = fecha.split('T')[0];
    if (simpleDate.includes('-')) {
      const [anio, mes, dia] = simpleDate.split('-');
      return `${dia}/${mes}/${anio}`;
    }
    return fecha;
  }
  return fecha;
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

onMounted(() => {
  cargarPagina();
});
</script>

<style scoped>
.animate-fade-in { animation: fadeIn 0.2s ease-out; }
@keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
.scrollbar-hide::-webkit-scrollbar { display: none; }
.scrollbar-hide { -ms-overflow-style: none; scrollbar-width: none; }
</style>