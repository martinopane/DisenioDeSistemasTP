<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-5xl mx-auto">

      <div class="mb-8">
        <h1 class="text-3xl font-bold text-indigo-400 mb-2">Mis Aportes</h1>
        <p class="text-slate-400">Gestiona el contenido y las solicitudes que has enviado a MetaMapa.</p>
      </div>

      <div class="flex border-b border-slate-700 mb-6">
        <button
            @click="tabActiva = 'hechos'"
            :class="['px-6 py-3 font-medium transition-colors border-b-2 outline-none',
                   tabActiva === 'hechos' ? 'border-indigo-500 text-indigo-400' : 'border-transparent text-slate-400 hover:text-white']">
          📰 Mis Hechos Reportados
        </button>
        <button
            @click="tabActiva = 'solicitudes'"
            :class="['px-6 py-3 font-medium transition-colors border-b-2 outline-none',
                   tabActiva === 'solicitudes' ? 'border-indigo-500 text-indigo-400' : 'border-transparent text-slate-400 hover:text-white']">
          🗑️ Mis Solicitudes de Baja
        </button>
      </div>

      <div v-if="tabActiva === 'hechos'">
        <div v-if="loadingHechos" class="text-center py-10 text-slate-500">Cargando hechos...</div>
        <div v-else-if="hechos.length === 0" class="bg-slate-800 p-8 rounded-lg text-center border border-slate-700">
          <p class="text-slate-400 mb-4">No has reportado ningún hecho todavía.</p>
          <router-link to="/nuevo-hecho" class="text-indigo-400 hover:underline">¡Reporta tu primer hecho!</router-link>
        </div>

        <div v-else class="grid gap-4">
          <div v-for="hecho in hechos" :key="hecho.id" class="bg-slate-800 p-4 rounded-lg border border-slate-700 hover:border-indigo-500 transition group flex flex-col gap-3">

            <div class="flex justify-between items-center">
              <div>
                <h3 class="font-bold text-lg text-indigo-100 group-hover:text-white transition-colors flex items-center gap-2">
                  {{ hecho.titulo }}

                  <span v-if="hecho.anonimo"
                        class="bg-slate-700 text-slate-300 text-[10px] px-2 py-0.5 rounded-full border border-slate-600 flex items-center gap-1 select-none"
                        title="Publicado como Anónimo">
                    🕵️ Anónimo
                  </span>
                </h3>
                <p class="text-sm text-slate-400">
                  {{ hecho.fechaHecho }} •
                  <span class="uppercase text-xs font-bold tracking-wide" :class="getEstadoColor(hecho.estado)">
                    {{ hecho.estado }}
                  </span>
                </p>
              </div>

              <router-link
                  v-if="hecho.estado !== 'RECHAZADA'"
                  :to="`/editar-hecho/${hecho.id}`"
                  class="bg-slate-700 hover:bg-indigo-600 text-white px-4 py-2 rounded text-sm transition-colors"
              >
                Editar
              </router-link>
              <span v-else class="text-xs text-red-500 font-bold border border-red-900/50 bg-red-900/10 px-2 py-1 rounded">
                BLOQUEADO
              </span>
            </div>

            <div v-if="hecho.estado === 'RECHAZADA'"
                 class="bg-red-900/20 border-l-4 border-red-600 p-3 rounded-r text-sm mt-2">
              <p class="font-bold text-red-400 text-xs uppercase mb-1">Motivo del bloqueo:</p>
              <p class="text-red-200 italic">"{{ hecho.comentarioRevision || 'Sin motivo especificado por el administrador.' }}"</p>
            </div>

          </div>
        </div>
      </div>

      <div v-if="tabActiva === 'solicitudes'">
        <div v-if="loadingSolicitudes" class="text-center py-10 text-slate-500">Cargando solicitudes...</div>
        <div v-else-if="solicitudes.length === 0" class="bg-slate-800 p-8 rounded-lg text-center border border-slate-700">
          <p class="text-slate-400">No has realizado ninguna solicitud de eliminación.</p>
        </div>

        <div v-else class="space-y-4">
          <div v-for="sol in solicitudes" :key="sol.id" class="bg-slate-800 p-5 rounded-lg border border-slate-700 flex flex-col gap-3 transition hover:bg-slate-800/80">

            <div class="flex justify-between items-start">
              <div>
                <span class="text-xs font-mono text-slate-500 block mb-1">{{ sol.fechaSolicitud }}</span>
                <h4 class="text-white font-medium text-lg">
                  Hecho reportado: <span class="text-indigo-300 font-bold">{{ sol.hechoTitulo }}</span>
                </h4>
              </div>

              <span :class="['px-3 py-1 rounded text-xs uppercase font-bold tracking-wider border', getEstadoSolicitudStyle(sol.estado)]">
                {{ sol.estado }}
              </span>
            </div>

            <div class="bg-slate-900/50 p-4 rounded border border-slate-700/50">
              <p class="text-xs text-slate-500 uppercase font-semibold mb-1">Tu Comentario / Motivo:</p>
              <p class="text-sm text-slate-300 italic">"{{ sol.motivo }}"</p>
            </div>

          </div>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import apiClient from '../api/axiosClient';

const tabActiva = ref('hechos');

const hechos = ref([]);
const solicitudes = ref([]);
const loadingHechos = ref(false);
const loadingSolicitudes = ref(false);

const cargarHechos = async () => {
  loadingHechos.value = true;
  try {
    const res = await apiClient.get('/mis-hechos');
    hechos.value = res.data;
  } catch (e) {
    console.error("Error cargando hechos", e);
  } finally {
    loadingHechos.value = false;
  }
};

const cargarSolicitudes = async () => {
  loadingSolicitudes.value = true;
  try {
    const res = await apiClient.get('/mis-solicitudes');
    solicitudes.value = res.data;
  } catch (e) {
    console.error("Error cargando solicitudes", e);
  } finally {
    loadingSolicitudes.value = false;
  }
};

const getEstadoColor = (estado) => {
  if (estado === 'PUBLICADO' || estado === 'ACEPTADA') return 'text-emerald-400';
  if (estado === 'PENDIENTE') return 'text-amber-400';
  if (estado === 'RECHAZADA') return 'text-red-400';
  return 'text-slate-400';
};

const getEstadoSolicitudStyle = (estado) => {
  if (!estado) return 'bg-slate-700 text-slate-300 border-slate-600';
  switch (estado.toUpperCase()) {
    case 'PENDIENTE':
      return 'bg-yellow-500/10 text-yellow-500 border-yellow-500/20';
    case 'ACEPTADO':
    case 'APROBADO':
      return 'bg-emerald-500/10 text-emerald-500 border-emerald-500/20';
    case 'RECHAZADO':
      return 'bg-red-500/10 text-red-500 border-red-500/20';
    default:
      return 'bg-slate-700 text-slate-300 border-slate-600';
  }
};

onMounted(() => {
  cargarHechos();
  cargarSolicitudes();
});
</script>