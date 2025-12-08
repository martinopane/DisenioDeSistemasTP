<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-7xl mx-auto">

      <div class="flex justify-between items-center mb-8 border-b border-slate-700 pb-4">
        <div>
          <h1 class="text-3xl font-bold text-indigo-400">Panel de Revisión</h1>
          <p class="text-slate-400 text-sm">Validación de hechos reportados por contribuyentes</p>
        </div>
        <div class="bg-slate-800 px-4 py-2 rounded-lg border border-slate-700">
          <span class="text-2xl font-bold text-indigo-400">{{ pendientes.length }}</span>
          <span class="text-xs text-slate-400 ml-2 uppercase tracking-wider">Pendientes</span>
        </div>
      </div>

      <div class="grid grid-cols-1 lg:grid-cols-3 gap-6 h-[calc(100vh-180px)]">

        <div class="lg:col-span-1 bg-slate-800 rounded-xl border border-slate-700 overflow-hidden flex flex-col">
          <div class="p-4 bg-slate-800 border-b border-slate-700 shadow-sm z-10">
            <h3 class="font-bold text-slate-300">Cola de Revisión</h3>
          </div>

          <div class="overflow-y-auto flex-1 p-2 space-y-2 custom-scrollbar">
            <div v-if="loading" class="text-center py-10 text-slate-500">Cargando...</div>
            <div v-else-if="pendientes.length === 0" class="text-center py-10 text-slate-500 flex flex-col items-center">
              <span class="text-4xl mb-2">🎉</span>
              <p>¡Todo al día!</p>
            </div>

            <div
                v-for="hecho in pendientes"
                :key="hecho.id"
                @click="seleccionarHecho(hecho)"
                :class="['p-4 rounded-lg cursor-pointer transition-all border text-left',
                       hechoSeleccionado?.id === hecho.id
                       ? 'bg-indigo-600/20 border-indigo-500 ring-1 ring-indigo-500'
                       : 'bg-slate-700/30 border-slate-700 hover:bg-slate-700 hover:border-slate-600']"
            >
              <div class="flex justify-between items-start mb-1">
                <span class="text-xs font-mono text-indigo-300">{{ hecho.fechaHecho }}</span>
                <span v-if="hecho.anonimo" class="text-[10px] bg-slate-700 px-1.5 rounded text-slate-400">Anónimo</span>
                <span v-else class="text-[10px] bg-indigo-900/50 px-1.5 rounded text-indigo-200">
                  {{ hecho.contribuyente?.nombre || 'Usuario' }}
                </span>
              </div>
              <h4 class="font-bold text-sm text-white line-clamp-2">{{ hecho.titulo }}</h4>
              <p class="text-xs text-slate-400 mt-1 flex items-center gap-1">
                📍 {{ hecho.ubicacion?.localidad || hecho.ubicacion?.provincia || 'Ubicación desconocida' }}
              </p>
            </div>
          </div>
        </div>

        <div class="lg:col-span-2 bg-slate-800 rounded-xl border border-slate-700 flex flex-col relative overflow-hidden">

          <div v-if="!hechoSeleccionado" class="flex-1 flex flex-col items-center justify-center text-slate-500">
            <svg class="w-16 h-16 mb-4 opacity-20" fill="currentColor" viewBox="0 0 20 20"><path d="M9 2a1 1 0 000 2h2a1 1 0 100-2H9z" /><path fill-rule="evenodd" d="M4 5a2 2 0 012-2 3 3 0 003 3h2a3 3 0 003-3 2 2 0 012 2v11a2 2 0 01-2 2H6a2 2 0 01-2-2V5zm8 3a1 1 0 011 1v6a1 1 0 11-2 0V9a1 1 0 011-1z" clip-rule="evenodd" /></svg>
            <p>Selecciona un hecho de la lista para revisarlo</p>
          </div>

          <div v-else class="flex flex-col h-full">
            <div class="flex-1 overflow-y-auto p-6 custom-scrollbar">
              <div class="flex gap-2 mb-4">
                <span class="bg-indigo-500/10 text-indigo-300 border border-indigo-500/30 px-3 py-1 rounded-full text-xs font-bold">
                  {{ hechoSeleccionado.categoria?.nombre }}
                </span>
                <span class="bg-slate-700 text-slate-300 border border-slate-600 px-3 py-1 rounded-full text-xs">
                  ID: {{ hechoSeleccionado.id }}
                </span>
              </div>

              <h2 class="text-2xl font-bold text-white mb-4">{{ hechoSeleccionado.titulo }}</h2>

              <div class="bg-slate-900/50 p-4 rounded-lg border border-slate-700 mb-6">
                <h5 class="text-xs font-bold text-slate-500 uppercase mb-2">Descripción del Contribuyente</h5>
                <p class="text-slate-300 leading-relaxed whitespace-pre-line">{{ hechoSeleccionado.descripcion }}</p>
              </div>

              <div class="grid grid-cols-2 gap-4 mb-6">
                <div class="bg-slate-900 rounded-lg h-32 flex items-center justify-center border border-slate-700 text-xs text-slate-500">
                  🗺️ Coordenadas: {{ hechoSeleccionado.ubicacion?.latitud }}, {{ hechoSeleccionado.ubicacion?.longitud }}
                </div>
                <div class="bg-slate-900 rounded-lg h-32 flex items-center justify-center border border-slate-700 text-xs text-slate-500">
                  📷 {{ hechoSeleccionado.contenidosMultimedia?.length || 0 }} Archivos adjuntos
                </div>
              </div>
            </div>

            <div class="p-4 bg-slate-900 border-t border-slate-700">

              <div class="mb-3">
                <label class="block text-xs font-medium text-slate-400 mb-1">Comentario de Revisión (Obligatorio para Rechazar/Sugerir)</label>
                <input v-model="comentario" type="text"
                       class="w-full bg-slate-800 border border-slate-600 rounded p-2 text-sm focus:border-indigo-500 outline-none text-white"
                       placeholder="Escribe el motivo o sugerencia..." />
              </div>

              <div class="flex gap-3">
                <button @click="procesarRevision('APROBAR')" :disabled="procesando"
                        class="flex-1 bg-emerald-600 hover:bg-emerald-500 text-white font-bold py-2 rounded-lg transition-colors flex justify-center items-center gap-2">
                  ✅ Aprobar
                </button>

                <button @click="procesarRevision('SUGERIR')" :disabled="procesando"
                        class="flex-1 bg-amber-600 hover:bg-amber-500 text-white font-bold py-2 rounded-lg transition-colors flex justify-center items-center gap-2">
                  ⚠️ Sugerir Cambios
                </button>

                <button @click="procesarRevision('RECHAZAR')" :disabled="procesando"
                        class="flex-1 bg-red-600 hover:bg-red-500 text-white font-bold py-2 rounded-lg transition-colors flex justify-center items-center gap-2">
                  🚫 Rechazar
                </button>
              </div>
            </div>
          </div>

        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axiosAdmin from '../api/axiosAdmin'; // Importante: usar el cliente ADMIN (puerto 8081)

const pendientes = ref([]);
const hechoSeleccionado = ref(null);
const comentario = ref('');
const loading = ref(true);
const procesando = ref(false);

const cargarPendientes = async () => {
  loading.value = true;
  try {
    const { data } = await axiosAdmin.get('/hechos/pendientes');
    pendientes.value = data;
    // Si el hecho seleccionado ya no está en la lista (se aprobó), limpiamos la selección
    if (hechoSeleccionado.value && !pendientes.value.find(h => h.id === hechoSeleccionado.value.id)) {
      hechoSeleccionado.value = null;
    }
  } catch (error) {
    console.error("Error cargando pendientes:", error);
  } finally {
    loading.value = false;
  }
};

const seleccionarHecho = (hecho) => {
  hechoSeleccionado.value = hecho;
  comentario.value = ''; // Limpiar comentario al cambiar
};

const procesarRevision = async (accion) => {
  if ((accion === 'RECHAZAR' || accion === 'SUGERIR') && !comentario.value.trim()) {
    alert("Debes ingresar un comentario para rechazar o sugerir cambios.");
    return;
  }

  procesando.value = true;
  try {
    await axiosAdmin.post(`/hechos/${hechoSeleccionado.value.id}/revision`, {
      accion: accion,
      comentario: comentario.value
    });

    // Éxito
    await cargarPendientes(); // Recargar lista
    hechoSeleccionado.value = null;
    comentario.value = '';

  } catch (error) {
    console.error("Error en revisión:", error);
    alert("Error al procesar la revisión.");
  } finally {
    procesando.value = false;
  }
};

onMounted(() => {
  cargarPendientes();
});
</script>

<style scoped>
.custom-scrollbar::-webkit-scrollbar {
  width: 6px;
}
.custom-scrollbar::-webkit-scrollbar-track {
  background: #1e293b;
}
.custom-scrollbar::-webkit-scrollbar-thumb {
  background: #475569;
  border-radius: 10px;
}
.custom-scrollbar::-webkit-scrollbar-thumb:hover {
  background: #64748b;
}
</style>