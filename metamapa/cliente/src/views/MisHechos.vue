<template>
  <div class="min-h-screen bg-slate-900 py-10 px-4 sm:px-6 lg:px-8">
    <div class="max-w-7xl mx-auto mb-10 flex flex-col md:flex-row justify-between items-end gap-4 border-b border-slate-700 pb-6">
      <div>
        <h1 class="text-4xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-indigo-400 to-cyan-400">
          Mis Aportes
        </h1>
        <p class="text-slate-400 mt-2">Gestiona y revisa el estado de tus contribuciones a la comunidad.</p>
      </div>
      <router-link
          to="/nuevo-hecho"
          class="bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-2 px-6 rounded-full shadow-lg shadow-indigo-500/30 transition-all transform hover:scale-105 flex items-center gap-2"
      >
        <span>+</span> Nuevo Hecho
      </router-link>
    </div>

    <div v-if="loading" class="flex justify-center items-center h-64">
      <div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-indigo-500"></div>
    </div>

    <div v-else-if="hechos.length === 0" class="flex flex-col items-center justify-center py-20 bg-slate-800/50 rounded-3xl border border-slate-700 border-dashed">
      <div class="text-6xl mb-4">📝</div>
      <h3 class="text-xl font-bold text-white">Aún no tienes aportes</h3>
      <p class="text-slate-400 text-center max-w-md mt-2 mb-6">
        Tus reportes ayudan a mantener informada a la comunidad. ¡Anímate a crear el primero!
      </p>
      <router-link to="/nuevo-hecho" class="text-indigo-400 hover:text-indigo-300 font-semibold underline decoration-2 underline-offset-4">
        Crear mi primer reporte
      </router-link>
    </div>

    <div v-else class="max-w-7xl mx-auto grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">

      <div
          v-for="hecho in hechos"
          :key="hecho.id"
          class="group relative bg-slate-800 rounded-2xl border border-slate-700 p-5 shadow-xl hover:shadow-2xl hover:shadow-indigo-500/10 transition-all duration-300 hover:-translate-y-1 flex flex-col"
      >
        <div class="absolute top-4 right-4">
          <span :class="['px-3 py-1 rounded-full text-xs font-bold border shadow-sm flex items-center gap-1.5', getStatusColor(hecho.estado)]">
            <span class="w-2 h-2 rounded-full bg-current animate-pulse"></span>
            {{ formatStatus(hecho.estado) }}
          </span>
        </div>

        <div class="text-xs font-mono text-slate-500 mb-2 flex items-center gap-1">
          📅 {{ formatDate(hecho.fechaHecho) }}
        </div>

        <h2 class="text-xl font-bold text-white mb-2 line-clamp-2 group-hover:text-indigo-400 transition-colors">
          {{ hecho.titulo }}
        </h2>

        <div class="flex items-center gap-3 text-xs text-slate-400 mb-4">
          <span class="bg-slate-700/50 px-2 py-1 rounded text-slate-300">
            🏷️ {{ hecho.categoria?.nombre || 'General' }}
          </span>
        </div>

        <div v-if="hecho.comentarioRevision" class="mt-auto mb-4 bg-orange-900/20 border-l-2 border-orange-500 p-3 rounded-r">
          <p class="text-xs text-orange-200 font-medium uppercase mb-1">Feedback de revisión:</p>
          <p class="text-sm text-orange-100 italic">"{{ hecho.comentarioRevision }}"</p>
        </div>
        <div v-else class="mt-auto"></div>

        <div class="pt-4 mt-2 border-t border-slate-700/50 flex justify-between items-center">

          <div v-if="esEditable(hecho)" class="w-full">
            <router-link
                :to="'/editar-hecho/' + hecho.id"
                class="w-full flex justify-center items-center gap-2 bg-slate-700 hover:bg-indigo-600 text-white py-2 px-4 rounded-lg transition-colors text-sm font-medium"
            >
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"></path></svg>
              Editar Hecho
            </router-link>
            <p class="text-[10px] text-center text-slate-500 mt-1">
              Disponible hasta el {{ getFechaLimite(hecho.fechaCarga) }}
            </p>
          </div>

          <div v-else class="w-full text-center">
            <span class="text-xs text-slate-500 cursor-not-allowed flex justify-center items-center gap-1 opacity-60">
              🔒 Edición cerrada
            </span>
          </div>

        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axiosClient from '../api/axiosClient';

const hechos = ref([]);
const loading = ref(true);

const cargarMisHechos = async () => {
  try {

    const { data } = await axiosClient.get('/api/hechos/mis-hechos');
    hechos.value = data;
  } catch (error) {
    console.error("Error cargando mis hechos:", error);
  } finally {
    loading.value = false;
  }
};

// --- Helpers Visuales ---

const getStatusColor = (estado) => {
  switch (estado) {
    case 'ACEPTADA': return 'bg-emerald-500/10 text-emerald-400 border-emerald-500/20';
    case 'ACEPTADA_CON_SUGERENCIA': return 'bg-cyan-500/10 text-cyan-400 border-cyan-500/20';
    case 'RECHAZADA': return 'bg-red-500/10 text-red-400 border-red-500/20';
    case 'PENDIENTE': default: return 'bg-amber-500/10 text-amber-400 border-amber-500/20';
  }
};

const formatStatus = (estado) => {
  const map = {
    'ACEPTADA': 'Aceptado',
    'ACEPTADA_CON_SUGERENCIA': 'Con Sugerencias',
    'RECHAZADA': 'Rechazado',
    'PENDIENTE': 'En Revisión'
  };
  return map[estado] || estado;
};

const formatDate = (fechaStr) => {
  if (!fechaStr) return '';
  const date = new Date(fechaStr);
  return date.toLocaleDateString('es-AR', { day: 'numeric', month: 'short', year: 'numeric' });
};

// --- Lógica de Negocio ---

const esEditable = (hecho) => {
  if (!hecho.fechaCarga) return false;
  const fechaCarga = new Date(hecho.fechaCarga);
  const fechaLimite = new Date(fechaCarga);
  fechaLimite.setDate(fechaLimite.getDate() + 7);
  return new Date() <= fechaLimite;
};

const getFechaLimite = (fechaCargaStr) => {
  if (!fechaCargaStr) return '';
  const fecha = new Date(fechaCargaStr);
  fecha.setDate(fecha.getDate() + 7);
  return fecha.toLocaleDateString('es-AR', { day: '2-digit', month: '2-digit' });
}

onMounted(() => {
  cargarMisHechos();
});
</script>