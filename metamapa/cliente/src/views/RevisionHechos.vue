<template>
  <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
    <div class="mb-6 flex items-center justify-between">
      <h1 class="text-3xl font-bold text-white">Revisión de Hechos</h1>
      <router-link to="/admin" class="text-indigo-400 hover:text-indigo-300">
        &larr; Volver al Panel
      </router-link>
    </div>

    <div v-if="loading" class="text-center py-12">
      <div class="text-indigo-400 text-xl animate-pulse">Cargando hechos pendientes...</div>
    </div>

    <div v-else-if="hechos.length === 0" class="bg-slate-800 rounded-lg p-12 text-center shadow-lg">
      <div class="text-5xl mb-4">🎉</div>
      <h3 class="text-xl font-medium text-white">¡Estás al día!</h3>
      <p class="text-slate-400 mt-2">No hay hechos pendientes de revisión en este momento.</p>
    </div>

    <div v-else class="grid gap-6">
      <div v-for="hecho in hechos" :key="hecho.id"
           class="bg-slate-800 rounded-lg shadow-lg border border-slate-700 overflow-hidden transition hover:border-slate-600">

        <div class="p-6">
          <div class="flex justify-between items-start mb-4">
            <div>
              <span class="inline-block px-2 py-1 text-xs font-semibold rounded-full bg-yellow-900/50 text-yellow-200 border border-yellow-700/50 mb-2">
                Pendiente
              </span>
              <h2 class="text-xl font-bold text-white">{{ hecho.titulo }}</h2>
              <p class="text-sm text-slate-400 mt-1">
                Por: {{ hecho.autor ? hecho.autor.usuario : 'Anónimo' }} |
                Fecha: {{ hecho.fechaHecho }}
              </p>
            </div>
          </div>

          <p class="text-slate-300 mb-6 bg-slate-900/50 p-4 rounded-md">{{ hecho.descripcion }}</p>

          <div class="flex flex-wrap gap-3 pt-4 border-t border-slate-700">

            <button @click="procesar(hecho, 'ACEPTAR')"
                    class="flex-1 bg-green-600 hover:bg-green-500 text-white px-4 py-2 rounded-md font-medium transition shadow-lg hover:shadow-green-500/20">
              ✅ Aceptar
            </button>

            <button @click="sugerirCambios(hecho)"
                    class="flex-1 bg-blue-600 hover:bg-blue-500 text-white px-4 py-2 rounded-md font-medium transition shadow-lg hover:shadow-blue-500/20">
              💡 Sugerir Cambios
            </button>

            <button @click="rechazarHecho(hecho)"
                    class="flex-1 bg-red-600 hover:bg-red-500 text-white px-4 py-2 rounded-md font-medium transition shadow-lg hover:shadow-red-500/20">
              🚫 Rechazar
            </button>

          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axiosClient from '../api/axiosClient';
import axiosAdmin from '../api/axiosAdmin';

const hechos = ref([]);
const loading = ref(true);

const cargarPendientes = async () => {
  loading.value = true;
  try {

    const { data } = await axiosAdmin.get('/admin/hechos/pendientes');
    hechos.value = data;
  } catch (error) {
    console.error("Error cargando pendientes:", error);
    alert("Error al cargar los hechos pendientes.");
  } finally {
    loading.value = false;
  }
};

const procesar = async (hecho, accion, comentario = "") => {
  if (!confirm(`¿Estás seguro de realizar la acción: ${accion}?`)) return;

  try {
    await axiosAdmin.post(`/admin/hechos/${hecho.id}/revision`, {
      accion: accion,
      comentario: comentario
    });

    // Eliminar de la lista local para que desaparezca visualmente
    hechos.value = hechos.value.filter(h => h.id !== hecho.id);
    alert(`Hecho procesado correctamente: ${accion}`);
  } catch (error) {
    console.error(`Error al ${accion}:`, error);
    alert("Ocurrió un error al procesar la solicitud.");
  }
};

const sugerirCambios = (hecho) => {
  const comentario = prompt("Ingrese la sugerencia para el autor:");
  if (comentario !== null && comentario.trim() !== "") {
    procesar(hecho, 'SUGERIR', comentario);
  }
};

const rechazarHecho = (hecho) => {
  const comentario = prompt("Ingrese el motivo del rechazo (obligatorio):");
  if (comentario !== null && comentario.trim() !== "") {
    procesar(hecho, 'RECHAZAR', comentario);
  } else if (comentario !== null) {
    alert("El motivo es obligatorio para rechazar.");
  }
};

onMounted(() => {
  cargarPendientes();
});
</script>