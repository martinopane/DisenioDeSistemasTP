<template>
  <div class="container mx-auto p-8">

    <div class="flex justify-between items-center mb-10">
      <div>
        <h1 class="text-4xl font-bold text-slate-900">Colecciones</h1>
        <p class="text-slate-500 mt-2">Explora grupos de eventos curados por la comunidad</p>
      </div>

      <div class="flex gap-4 items-center">
        <button
            v-if="userStore.hasRole('ADMIN')"
            @click="$router.push('/admin/crear-coleccion')"
            class="bg-green-600 hover:bg-green-700 text-white font-bold py-2 px-4 rounded shadow transition transform hover:scale-105 flex items-center gap-2"
        >
          <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4" />
          </svg>
          Nueva
        </button>
        <div class="relative">
          <input
              type="text"
              placeholder="Buscar colección..."
              class="pl-10 pr-4 py-2 border border-slate-300 rounded-full text-sm focus:ring-2 focus:ring-blue-500 focus:outline-none shadow-sm w-64"
          >
          <svg class="w-4 h-4 text-slate-400 absolute left-3 top-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path></svg>
        </div>
      </div>
    </div>

    <div v-if="cargando" class="flex justify-center py-20">
      <div class="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
    </div>

    <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">

      <div v-for="col in colecciones" :key="col.id" class="bg-white rounded-xl shadow-md hover:shadow-xl transition-all duration-300 overflow-hidden border border-slate-100 group flex flex-col">

        <div class="h-3 bg-gradient-to-r from-blue-500 to-indigo-600"></div>

        <div class="p-6 flex-grow">
          <div class="flex justify-between items-start mb-4">
            <span class="bg-blue-50 text-blue-700 text-xs font-bold px-2 py-1 rounded uppercase tracking-wide">
                {{ obtenerCategoria(col) }}
            </span>
            <span class="text-slate-400 text-xs flex items-center gap-1">
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
                ID: {{ col.handle }}
            </span>
          </div>

          <h2 class="text-xl font-bold text-slate-800 mb-2 group-hover:text-blue-600 transition-colors">
            {{ col.titulo }}
          </h2>

          <p class="text-slate-600 text-sm leading-relaxed line-clamp-3">
            {{ col.descripcion || 'Sin descripción disponible.' }}
          </p>
        </div>

        <div class="px-6 py-4 bg-slate-50 border-t border-slate-100 flex items-center justify-between">
          <div class="flex items-center gap-2 text-slate-500 text-sm">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 20l-5.447-2.724A1 1 0 013 16.382V5.618a1 1 0 011.447-.894L9 7m0 13l6-3m-6 3V7m6 10l4.553 2.276A1 1 0 0121 18.382V7.618a1 1 0 01-1.447-.894L15 7m0 13V7m0 0L9 7"></path></svg>

            <span class="font-semibold">
              {{ col.hechos_consensuados ? col.hechos_consensuados.length : 0 }} hechos
            </span>
          </div>

          <button
              @click="irAExplorar(col.handle)"
              class="text-blue-600 hover:text-blue-800 text-sm font-bold flex items-center gap-1 transition-transform transform hover:translate-x-1 cursor-pointer"
          >
            Explorar
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 8l4 4m0 0l-4 4m4-4H3"></path></svg>
          </button>
        </div>

      </div>
    </div>

    <div v-if="!cargando && colecciones.length === 0" class="text-center py-20 bg-white rounded-xl border border-dashed border-slate-300">
      <svg class="mx-auto h-12 w-12 text-slate-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"></path></svg>
      <h3 class="mt-2 text-sm font-medium text-slate-900">No hay colecciones</h3>
      <p class="mt-1 text-sm text-slate-500">Se el primero en crear una nueva colección.</p>

      <button
          v-if="userStore.hasRole('ADMIN')"
          @click="$router.push('/admin/crear-coleccion')"
          class="mt-4 text-blue-600 hover:underline font-semibold"
      >
        Crear Colección ahora
      </button>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axiosClient from '../api/axiosClient';
import { userStore } from '../stores/userStore';

const router = useRouter();
const colecciones = ref([]);
const cargando = ref(true);

const irAExplorar = (handle) => {
  if (handle) {
    router.push({ name: 'ExplorarColeccion', params: { handle: handle } });
  } else {
    console.error("Esta colección no tiene un handle válido.");
  }
};

// Nueva función para analizar los criterios y extraer la categoría
const obtenerCategoria = (col) => {
  // Si no hay criterios o es nulo
  if (!col.criterios || col.criterios === 'Todos') return 'General';

  // Si es un array (como lo configuramos en el backend)
  if (Array.isArray(col.criterios)) {
    // Busca el string que contiene "Categoría"
    const catCriterio = col.criterios.find(c =>
        c.toLowerCase().includes('categoría') || c.toLowerCase().includes('categoria')
    );

    if (catCriterio) {
      // "Categoría: Inundacion" -> split -> ["Categoría", " Inundacion"]
      return catCriterio.split(':')[1]?.trim() || 'Varios';
    }
  }

  return 'Varios';
};

onMounted(async () => {
  try {
    const response = await axiosClient.get('/colecciones'); // Asegúrate que este endpoint es el correcto para listar
    colecciones.value = response.data;
  } catch (error) {
    console.error("Error cargando colecciones", error);
  } finally {
    cargando.value = false;
  }
});
</script>