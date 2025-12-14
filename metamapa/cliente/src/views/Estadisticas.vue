<template>
  <div class="p-4 border-b border-slate-800 grid grid-cols-1 lg:grid-cols-2 gap-8">
    <div> <!-- Columna 1-->
      <h2 class="text-white font-bold text-lg mb-4">
        Categorias mas reportadas
      </h2>

      <div class="overflow-x-auto rounded-xl border border-slate-800 bg-slate-900/40 mb-8">
        <table class="min-w-full text-sm">
          <thead class="bg-slate-800/60 text-slate-300">
            <tr>
              <th class="px-4 py-3 text-left font-semibold">Categoría</th>
              <th class="px-4 py-3 text-left font-semibold">Hechos Totales</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="cat in top10" :key="cat.id" class="border-t border-slate-800 hover:bg-slate-800/40 transition">
              <td class="px-4 py-3 text-white">{{ cat.nombre }}</td>
              <td class="px-4 py-3 text-indigo-400 font-semibold">{{ cat.hechosTotales }}</td>
            </tr>
          </tbody>
        </table>
      </div>

      <h2 class="text-white font-bold text-lg mb-4">Solicitudes de eliminacion</h2>

      <div class="p-4 rounded-xl border border-slate-800 bg-slate-900/40">
        <div class="grid grid-cols-1 sm:grid-cols-3 gap-4 text-center mb-6">

          <div class="p-3 rounded-lg bg-slate-800/50 border border-slate-700">
            <p class="text-slate-400 text-sm">Totales</p>
            <p class="text-indigo-400 text-2xl font-bold">{{ solicitudesTotales }}</p>
          </div>

          <div class="p-3 rounded-lg bg-slate-800/50 border border-slate-700">
            <p class="text-slate-400 text-sm">Spam</p>
            <p class="text-red-400 text-2xl font-bold">{{ solicitudesSpam }}</p>
          </div>

          <div class="p-3 rounded-lg bg-slate-800/50 border border-slate-700">
            <p class="text-slate-400 text-sm">No spam</p>
            <p class="text-emerald-400 text-2xl font-bold">{{ solicitudesNoSpam }}</p>
          </div>

        </div>

        <GraficoTorta v-if="solicitudesTotales > 0" :labels="['No Spam', 'Spam']"
          :data="[solicitudesNoSpam, solicitudesSpam]" />
      </div>
    </div>

    <div> <!-- Columna 2-->
      <div class="flex items-center justify-between mb-3">
        <h2 class="text-white font-bold text-lg">Buscar</h2>
      </div>

      <!-- Buscador global -->
      <div class="relative mb-4">
        <!-- Icono -->
        <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
          <svg class="h-5 w-5 text-slate-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
              d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
          </svg>
        </div>

        <!-- Input -->
        <input v-model="searchGlobal" type="text" placeholder="Buscar categoría o colección..." class="w-full p-2 pl-10 rounded-lg bg-slate-800 text-white
           placeholder-slate-500 border border-slate-700
           focus:ring-2 focus:ring-indigo-500 transition" />
      </div>

      <!-- Resultados combinados -->
      <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">

        <div v-for="item in resultadosCombinados" :key="item.tipo + '-' + item.id" class="p-4 rounded-xl border border-slate-800 bg-slate-900/40 
                 hover:bg-slate-800/40 transition cursor-pointer">
          <div class="flex justify-between items-center">
            <p class="text-white font-semibold text-base">{{ item.nombre }}</p>

            <!-- Badge -->
            <span class="text-xs px-2 py-1 rounded-full" :class="item.tipo === 'categoria'
                ? 'bg-indigo-700/40 text-indigo-300 border border-indigo-700/60'
                : 'bg-emerald-700/40 text-emerald-300 border border-emerald-700/60'">
              {{ item.tipo === 'categoria' ? 'Categoría' : 'Colección' }}
            </span>
          </div>

          <!-- Subinfo -->
          <p class="text-slate-400 text-sm mt-1" v-if="item.tipo === 'coleccion'">
            Handle: <span class="text-indigo-400">{{ item.handle }}</span>
          </p>

          <p class="text-indigo-400 font-bold text-sm mt-1" v-if="item.tipo === 'categoria'">
            {{ item.hechosTotales }} hechos
          </p>

          <div class="mt-3 flex justify-end">
            <button @click="verEstadisticas(item)"
              class="text-indigo-400 hover:text-indigo-300 text-sm font-semibold transition">
              Ver estadísticas →
            </button>
          </div>
        </div>

        <!-- Si no hay búsqueda → no mostrar nada -->
        <div v-if="searchGlobal.length > 0 && resultadosCombinados.length === 0"
          class="col-span-2 text-center text-slate-500 mt-4">
          No se encontraron resultados.
        </div>

      </div>
    </div>
  </div>

  <!-- ======================= -->
  <!--   TODAS LAS CATEGORÍAS  -->
  <!-- ======================= -->
</template>



<script setup>
import { ref, onMounted, computed } from 'vue';
import apiClient from '../api/clientEstadisticas';
import { useRouter } from 'vue-router';
import GraficoTorta from '../components/GraficoTorta.vue';


const router = useRouter();

const solicitudesTotales = ref(0);
const solicitudesSpam = ref(0);
const solicitudesNoSpam = computed(() =>
  solicitudesTotales.value - solicitudesSpam.value
);


const categorias = ref([]);
const colecciones = ref([]);
const top10 = ref([]);
const searchGlobal = ref("");

// Cargar datos
onMounted(async () => {
  try {
    const resCat = await apiClient.get('/categorias');
    categorias.value = resCat.data;
    top10.value = categorias.value.slice(0, 10);

    const resCol = await apiClient.get('/colecciones');
    colecciones.value = resCol.data;

    const resSpam = await apiClient.get('/spam');
    solicitudesTotales.value = resSpam.data.solicitudesTotales;
    solicitudesSpam.value = resSpam.data.solicitudesSpam;

    solicitudesTotales.value = 10;
    solicitudesSpam.value = 5;

  } catch (err) {
    console.error("Error cargando datos:", err);
  }
});

/* -----------------------------------------
   FILTROS
------------------------------------------*/

const resultadosCombinados = computed(() => {
  const q = searchGlobal.value.toLowerCase().trim();
  if (q.length === 0) return []; // No mostrar nada mientras no se escribe

  const filtradasCategorias = categorias.value
    .filter(c => c.nombre.toLowerCase().includes(q))
    .map(c => ({ ...c, tipo: "categoria" }));

  const filtradasColecciones = colecciones.value
    .filter(col =>
      col.nombre.toLowerCase().includes(q) ||
      col.handle.toLowerCase().includes(q)
    )
    .map(col => ({ ...col, tipo: "coleccion" }));

  return [...filtradasCategorias, ...filtradasColecciones];
});


/* -----------------------------------------
   NAVEGACIÓN
------------------------------------------*/
const verEstadisticas = (item) => {
  if (item.tipo === "categoria") {
    router.push(`/estadisticas/categorias/${item.id}`);
  } else {
    router.push(`/estadisticas/colecciones/${item.id}`);
  }
};
</script>