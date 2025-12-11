<template>
  <div class="min-h-screen bg-slate-900 py-10 px-4 sm:px-6 lg:px-8">
    <div class="max-w-7xl mx-auto mb-10 border-b border-slate-700 pb-6 flex flex-col md:flex-row justify-between items-end gap-4">
      <div>
        <h1 class="text-4xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-indigo-400 to-cyan-400">
          Mis Aportes
        </h1>
        <p class="text-slate-400 mt-2">
          Usuario: <span class="text-white font-medium">{{ userStore.user?.nombre }}</span>
          <span v-if="userStore.user?.email" class="text-slate-500 text-sm"> ({{ userStore.user?.email }})</span>
        </p>
      </div>

      <button
          @click="cargarMisHechos"
          class="flex items-center gap-2 bg-slate-800 hover:bg-slate-700 text-indigo-400 font-bold py-2 px-4 rounded-lg border border-slate-700 transition-all hover:border-indigo-500"
      >
        <span>🔄</span> Actualizar
      </button>
    </div>

    <div v-if="loading" class="flex flex-col justify-center items-center py-20">
      <div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-indigo-500 mb-4"></div>
      <p class="text-slate-500 animate-pulse">Consultando blockchain de hechos...</p>
    </div>

    <div v-else-if="hechos.length === 0" class="flex flex-col items-center justify-center py-20 bg-slate-800/50 rounded-3xl border border-slate-700 border-dashed">
      <div class="text-6xl mb-4">📂</div>
      <h3 class="text-xl font-bold text-white">No se encontraron hechos</h3>
      <p class="text-slate-400 mt-2">Tus reportes aparecerán aquí una vez creados.</p>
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

        <p class="text-slate-400 text-sm line-clamp-3 mb-4 flex-grow">
          {{ hecho.descripcion }}
        </p>

        <div class="pt-4 mt-auto border-t border-slate-700/50 flex justify-between items-center">
          <div class="text-xs text-slate-500">
            ID: <span class="font-mono text-slate-400">#{{ hecho.id }}</span>
          </div>

          <div v-if="esEditable(hecho)">
            <router-link
                :to="'/editar-hecho/' + hecho.id"
                class="text-indigo-400 hover:text-indigo-300 font-bold text-xs bg-indigo-900/20 px-3 py-1.5 rounded border border-indigo-500/30 hover:border-indigo-500 transition-colors"
            >
              Editar Hecho
            </router-link>
          </div>
          <div v-else>
            <span class="text-xs text-slate-600 cursor-not-allowed">🔒 Cerrado</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue';
import axiosClient from '../api/axiosClient';
import { userStore } from '../stores/userStore';

// Logs para confirmar versión
console.log("📢 [VUE] Componente MisHechos (Versión FINAL COMPLETA) montado");

const hechos = ref([]);
const loading = ref(true);

// --- FUNCIONES AUXILIARES (Estas faltaban y daban error) ---

const getStatusColor = (estado) => {
  switch (estado) {
    case 'ACEPTADO': return 'bg-green-900/30 text-green-400 border-green-500/50';
    case 'RECHAZADO': return 'bg-red-900/30 text-red-400 border-red-500/50';
    case 'PENDIENTE': return 'bg-yellow-900/30 text-yellow-400 border-yellow-500/50';
    default: return 'bg-slate-700 text-slate-300 border-slate-600';
  }
};

const formatStatus = (estado) => {
  if (!estado) return 'Desconocido';
  return estado.charAt(0).toUpperCase() + estado.slice(1).toLowerCase();
};

const formatDate = (fecha) => {
  if (!fecha) return '-';
  try {
    return new Date(fecha).toLocaleDateString('es-AR', {
      day: '2-digit', month: '2-digit', year: 'numeric'
    });
  } catch (e) { return fecha; }
};

const esEditable = (hecho) => {
  // Solo se puede editar si está Pendiente
  return hecho.estado === 'PENDIENTE';
};
// -----------------------------------------------------------

const cargarMisHechos = async () => {
  loading.value = true;
  try {
    console.log("📡 [VUE] Solicitando hechos...");
    const { data } = await axiosClient.get('/hechos/mis-hechos');

    console.log("📦 [VUE] Hechos cargados:", data.length);
    hechos.value = data;
  } catch (error) {
    console.error("❌ [VUE] Error:", error);
  } finally {
    loading.value = false;
  }
};

onMounted(() => {
  setTimeout(cargarMisHechos, 100);
});
</script>