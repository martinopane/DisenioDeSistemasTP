<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-6xl mx-auto">

      <div class="flex justify-between items-center mb-8 border-b border-slate-700 pb-4">
        <div>
          <h1 class="text-3xl font-bold text-red-400">Solicitudes de Eliminación</h1>
          <p class="text-slate-400 text-sm mt-1">Gestionar peticiones de baja de contenido.</p>
        </div>
        <button @click="$router.push('/admin')" class="text-sm text-slate-400 hover:text-white flex items-center gap-1">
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
              <p class="text-xs text-slate-500 uppercase font-bold mb-1">Hecho Reportado:</p>
              <router-link v-if="solicitud.hecho" :to="'/editar-hecho/' + solicitud.id_hecho" class="text-indigo-400 hover:underline font-medium">
                Ver hecho #{{ solicitud.id_hecho }}
              </router-link>
              <span v-else class="text-gray-500 italic">Hecho no disponible</span>
            </div>

            <div class="mt-3 text-xs text-slate-500">
              Solicitado por: <span class="text-slate-300">{{ solicitud.nombre_solicitante || 'Usuario' }}</span>
            </div>
          </div>

          <div class="flex flex-col justify-center gap-3 min-w-[150px]">
            <button
                @click="resolverSolicitud(solicitud.id, 'APROBAR')"
                :disabled="procesando === solicitud.id"
                class="w-full bg-red-600 hover:bg-red-700 text-white font-bold py-2 px-4 rounded transition flex items-center justify-center gap-2 disabled:opacity-50"
            >
              <span v-if="procesando === solicitud.id" class="animate-spin">⌛</span>
              Aprobar solicitud
            </button>

            <button
                @click="resolverSolicitud(solicitud.id, 'RECHAZAR')"
                :disabled="procesando === solicitud.id"
                class="w-full bg-slate-700 hover:bg-slate-600 text-white font-bold py-2 px-4 rounded transition disabled:opacity-50"
            >
              Rechazar
            </button>
          </div>

        </div>
      </div>

    </div>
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
const procesando = ref(null);

onMounted(async () => {
  if (!userStore.isAuthenticated) {
    router.push('/login');
    return;
  }
  if (!userStore.isAdmin) {
    alert("Acceso denegado.");
    router.push('/');
    return;
  }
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

const resolverSolicitud = async (id, accion) => {
  const confirmMsg = accion === 'APROBAR'
      ? '¿Confirmas que deseas eliminar el hecho asociado?'
      : '¿Deseas rechazar esta solicitud y mantener el hecho?';

  if (!confirm(confirmMsg)) return;

  procesando.value = id;
  try {

    const endpoint = accion === 'APROBAR' ? 'aprobar' : 'rechazar';


    await axiosAdmin.post(`/admin/solicitudes/${id}/${endpoint}`, {});

    solicitudes.value = solicitudes.value.filter(s => s.id !== id);
    alert(`Solicitud ${accion === 'APROBAR' ? 'aprobada' : 'rechazada'} correctamente.`);

  } catch (error) {
    console.error(error);
    alert("Error al procesar: " + (error.response?.data || "Error de servidor"));
  } finally {
    procesando.value = null;
  }
};

const formatDate = (fechaStr) => {
  if (!fechaStr) return '';
  return new Date(fechaStr).toLocaleDateString();
};
</script>