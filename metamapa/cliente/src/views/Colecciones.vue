<template>
  <div class="max-w-7xl mx-auto px-4 py-10 w-full">

    <div class="flex flex-col md:flex-row justify-between items-center mb-8">
      <div>
        <h1 class="text-3xl font-bold text-white mb-2">Colecciones</h1>
        <p class="text-slate-400 text-lg">Explorá las colecciones de hechos disponibles.</p>
      </div>
      <button class="mt-4 md:mt-0 bg-indigo-600 hover:bg-indigo-700 text-white font-semibold py-2 px-5 rounded-lg shadow transition">
        + Crear Colección
      </button>
    </div>

    <div v-if="cargando" class="text-center py-20">
      <div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-indigo-500 mx-auto"></div>
      <p class="text-slate-500 mt-4">Cargando datos...</p>
    </div>

    <div v-else-if="colecciones.length === 0" class="bg-slate-800 p-8 rounded-lg text-center border border-slate-700">
      <p class="text-slate-400 text-xl">No se encontraron colecciones.</p>
    </div>

    <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">

      <div v-for="col in colecciones" :key="col.id" class="bg-[#1e293b] border border-slate-700 rounded-lg overflow-hidden shadow-lg hover:shadow-2xl transition duration-300 flex flex-col h-full">

        <div class="p-6 flex-grow">
          <h5 class="text-xl font-bold text-white mb-1">{{ col.titulo || 'Sin Título' }}</h5>
          <h6 class="text-sm text-indigo-400 font-mono mb-4">{{ col.handle || '#' }}</h6>
          <p class="text-slate-400 text-sm leading-relaxed line-clamp-3">
            {{ col.descripcion || 'Sin descripción disponible.' }}
          </p>
        </div>

        <div class="px-6 py-4 bg-slate-900/50 border-t border-slate-700 flex justify-between items-center">
          <button @click="verDetalle(col.id)" class="text-slate-300 hover:text-white text-sm font-medium transition flex items-center">
            Ver Hechos <span class="ml-1 text-indigo-500">&rarr;</span>
          </button>
          <span class="text-xs text-slate-600 bg-slate-800 px-2 py-1 rounded border border-slate-700">
               {{ col.cantidadHechos || 0 }} items
            </span>
        </div>

      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import apiClient from '../api/axiosClient'; // Usamos tu cliente real
import { useRouter } from 'vue-router';

const colecciones = ref([]);
const cargando = ref(true);
const router = useRouter();

onMounted(async () => {
  try {
    const res = await apiClient.get('/colecciones');
    colecciones.value = res.data;
  } catch (e) {
    console.error("Error:", e);
  } finally {
    cargando.value = false;
  }
});

const verDetalle = (id) => {
  // Aquí redirigirías a la vista de detalle
  // router.push(`/colecciones/${id}`);
  console.log("Ver colección", id);
};
</script>