<template>
  <div class="min-h-screen bg-slate-900 text-white p-6 relative">
    <div class="max-w-6xl mx-auto">

      <div class="flex justify-between items-center mb-8 border-b border-slate-700 pb-4">
        <div>
          <h1 class="text-3xl font-bold text-red-400">Solicitudes de Eliminación</h1>
          <p class="text-slate-400 text-sm mt-1">Gestionar peticiones de baja de contenido.</p>
        </div>
        <button @click="$router.push('/admin')" class="text-sm text-slate-400 hover:text-white flex items-center gap-1 transition-colors">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18"/></svg>
          Volver al Panel
        </button>
      </div>

      <div v-if="loading" class="text-center py-20">
        <div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-red-500 mx-auto"></div>
        <p class="text-slate-500 mt-4">Cargando solicitudes...</p>
      </div>

      <div v-else-if="solicitudes.length === 0" class="text-center py-20 bg-slate-800 rounded-xl border border-slate-700 border-dashed">
        <div class="text-5xl mb-4">✅</div>
        <h3 class="text-xl font-bold text-white">Todo limpio</h3>
        <p class="text-slate-400">No hay solicitudes pendientes de revisión.</p>
      </div>

      <div v-else class="grid gap-6">
        <div v-for="solicitud in solicitudes" :key="solicitud.id" class="bg-slate-800 rounded-xl border border-slate-700 p-6 flex flex-col md:flex-row gap-6 hover:border-red-500/50 transition-colors">

          <div class="flex-grow">
            <div class="flex items-center gap-3 mb-2">
              <span class="px-2 py-1 rounded text-xs font-bold bg-red-900/50 text-red-300 border border-red-900">
                PENDIENTE
              </span>
              <span class="text-xs text-slate-500">{{ formatDate(solicitud.fechaSolicitud) }}</span>
            </div>

            <h3 class="text-lg font-bold text-white mb-2">
              Motivo: <span class="text-slate-300 font-normal">{{ solicitud.descripcion }}</span>
            </h3>

            <div class="bg-slate-900/50 p-4 rounded-lg border border-slate-700 mt-3">
              <p class="text-xs text-slate-500 uppercase font-bold mb-2">Hecho Reportado:</p>

              <div v-if="solicitud.hecho">
                <h4 class="text-white font-semibold text-sm mb-1">
                  {{ solicitud.hecho.titulo || 'Sin título' }}
                </h4>

                <div v-if="solicitud.hecho.ubicacion" class="flex items-center gap-1 text-xs text-slate-400 mb-2">
                  <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
                  <span>
      {{ solicitud.hecho.ubicacion.localidad || '?' }}, {{ solicitud.hecho.ubicacion.provincia || '?' }}
    </span>
                </div>

                <div v-if="solicitud.hecho.multimedia && solicitud.hecho.multimedia.length > 0" class="flex flex-wrap gap-2 mb-3">
                  <div v-for="media in solicitud.hecho.multimedia" :key="media.id" class="relative group">
                    <img
                        :src="getUrlImagen(media.id)"
                        class="w-16 h-16 object-cover rounded-md border border-slate-600 hover:border-indigo-400 transition-colors cursor-pointer"
                        alt="Evidencia"
                        @click="abrirImagen(getUrlImagen(media.id))"
                    >
                    <div v-if="media.tipo === 'VIDEO'" class="absolute inset-0 flex items-center justify-center bg-black/30 group-hover:bg-transparent transition pointer-events-none">
                      <span class="text-white text-xs">▶</span>
                    </div>
                  </div>
                </div>

              </div>

              <span v-else class="text-gray-500 italic text-sm">
    ⚠️ El hecho asociado no se encuentra disponible (pudo haber sido borrado).
  </span>
            </div>

            <div class="mt-3 text-xs text-slate-500">
              Solicitado por: <span class="text-slate-300">{{ solicitud.nombre_solicitante || 'Usuario' }}</span>
            </div>
          </div>

          <div class="flex flex-col justify-center gap-3 min-w-[150px]">
            <button
                @click="abrirModalConfirmacion(solicitud, 'APROBAR')"
                class="w-full bg-red-600 hover:bg-red-700 text-white font-bold py-2 px-4 rounded transition flex items-center justify-center gap-2"
            >
              Aprobar baja
            </button>

            <button
                @click="abrirModalConfirmacion(solicitud, 'RECHAZAR')"
                class="w-full bg-slate-700 hover:bg-slate-600 text-white font-bold py-2 px-4 rounded transition"
            >
              Rechazar
            </button>
          </div>
        </div>
      </div>
    </div>

    <div v-if="modal.visible" class="fixed inset-0 z-50 flex items-center justify-center p-4 bg-slate-950/80 backdrop-blur-sm transition-opacity">
      <div class="bg-slate-800 rounded-xl shadow-2xl border border-slate-600 w-full max-w-md p-6 transform transition-all scale-100">

        <h3 class="text-xl font-bold text-white mb-2">
          {{ modal.accion === 'APROBAR' ? '¿Aprobar eliminación?' : '¿Rechazar solicitud?' }}
        </h3>

        <p class="text-slate-300 text-sm mb-6 leading-relaxed">
          {{ modal.mensaje }}
        </p>

        <div class="flex justify-end gap-3">
          <button @click="cerrarModal" :disabled="procesando" class="text-slate-400 hover:text-white text-sm px-4 py-2 font-medium transition-colors">
            Cancelar
          </button>

          <button
              @click="ejecutarAccion"
              :disabled="procesando"
              :class="modal.accion === 'APROBAR' ? 'bg-red-600 hover:bg-red-700' : 'bg-blue-600 hover:bg-blue-700'"
              class="text-white text-sm px-4 py-2 rounded-lg transition flex items-center gap-2 font-bold shadow-lg"
          >
            <span v-if="procesando" class="w-3 h-3 border-2 border-white/30 border-t-white rounded-full animate-spin"></span>
            {{ procesando ? 'Procesando...' : 'Confirmar' }}
          </button>
        </div>
      </div>
    </div>

    <Transition
        enter-active-class="transform ease-out duration-300 transition"
        enter-from-class="translate-y-2 opacity-0 sm:translate-y-0 sm:translate-x-2"
        enter-to-class="translate-y-0 opacity-100 sm:translate-x-0"
        leave-active-class="transition ease-in duration-100"
        leave-from-class="opacity-100"
        leave-to-class="opacity-0"
    >
      <div v-if="notificacion.visible" class="fixed bottom-6 right-6 z-[60] bg-slate-800 border-l-4 rounded shadow-2xl p-4 flex items-center gap-4 max-w-sm"
           :class="notificacion.tipo === 'error' ? 'border-red-500' : 'border-green-500'">

        <div class="flex-shrink-0 rounded-full p-1" :class="notificacion.tipo === 'error' ? 'bg-red-500/10 text-red-400' : 'bg-green-500/10 text-green-400'">
          <svg v-if="notificacion.tipo === 'success'" class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path></svg>
          <svg v-else class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
        </div>

        <div>
          <h4 class="font-bold text-white text-sm">
            {{ notificacion.tipo === 'error' ? 'Error' : 'Operación Exitosa' }}
          </h4>
          <p class="text-slate-400 text-xs mt-0.5 leading-snug">{{ notificacion.mensaje }}</p>
        </div>
      </div>
    </Transition>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axiosAdmin from '../api/axiosAdmin';
import { userStore } from '../stores/userStore';

const router = useRouter();
const solicitudes = ref([]);
const loading = ref(true);
const procesando = ref(false);
const config = window.config || { API_URL: 'http://localhost:8080' };
const API_URL = config.API_URL;

// Estado para el Modal y Notificaciones
const modal = ref({ visible: false, id: null, accion: null, mensaje: '' });
const notificacion = ref({ visible: false, mensaje: '', tipo: 'success' });

onMounted(async () => {
  if (!userStore.isAuthenticated) { router.push('/login'); return; }
  if (!userStore.isAdmin) { alert("Acceso denegado."); router.push('/'); return; }
  cargarSolicitudes();
});

const cargarSolicitudes = async () => {
  loading.value = true;
  try {
    const { data } = await axiosAdmin.get('/admin/solicitudes?estado=PENDIENTE');
    solicitudes.value = data;
  } catch (error) {
    console.error("Error cargando solicitudes:", error);
  } finally {
    loading.value = false;
  }
};

// --- LÓGICA DEL MODAL ---
const abrirModalConfirmacion = (solicitud, accion) => {
  const mensaje = accion === 'APROBAR'
      ? `Estás a punto de eliminar permanentemente el hecho "${solicitud.hecho?.titulo || 'Desconocido'}". Esta acción no se puede deshacer.`
      : `Se rechazará la solicitud y el hecho permanecerá publicado.`;

  modal.value = {
    visible: true,
    id: solicitud.id,
    accion: accion,
    mensaje: mensaje
  };
};

const cerrarModal = () => {
  modal.value.visible = false;
  modal.value.id = null;
};

// --- LÓGICA DE EJECUCIÓN ---
const ejecutarAccion = async () => {
  if (!modal.value.id) return;

  procesando.value = true;
  const { id, accion } = modal.value;

  try {
    const endpoint = accion === 'APROBAR' ? 'aprobar' : 'rechazar';

    await axiosAdmin.post(`/admin/solicitudes/${id}/${endpoint}`, {});


    solicitudes.value = solicitudes.value.filter(s => s.id !== id);


    cerrarModal();
    mostrarNotificacion(`Solicitud ${accion === 'APROBAR' ? 'aprobada' : 'rechazada'} correctamente.`);

  } catch (error) {
    console.error(error);
    cerrarModal(); // Cerramos modal para mostrar el error
    mostrarNotificacion("Error al procesar: " + (error.response?.data || "Error de servidor"), 'error');
  } finally {
    procesando.value = false;
  }
};

// --- LÓGICA DE NOTIFICACIÓN ---
const mostrarNotificacion = (mensaje, tipo = 'success') => {
  notificacion.value = { visible: true, mensaje, tipo };
  setTimeout(() => {
    notificacion.value.visible = false;
  }, 4000);
};

const formatDate = (fechaStr) => {
  if (!fechaStr) return '';
  return new Date(fechaStr).toLocaleDateString();
};

const getUrlImagen = (id) => {
  return `${API_URL}/api/multimedia/${id}`;
};

// Opcional: Si quieres hacer click en la imagen para agrandarla
const abrirImagen = (url) => {
  window.open(url, '_blank');
};
</script>