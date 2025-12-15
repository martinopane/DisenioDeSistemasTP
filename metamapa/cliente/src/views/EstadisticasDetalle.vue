<template>
  <div class="bg-[#0f172a] min-h-screen flex justify-center">
    <div class="w-full max-w-2xl border-x border-slate-800 min-h-screen">

      <div class="p-4">

        <div class="flex justify-between items-center mb-4">
          <h1 class="text-2xl font-bold text-indigo-400">
            {{ datos?.nombre }}
          </h1>

          <button @click="exportarDetalleCSV" class="text-sm px-3 py-1 rounded-lg bg-slate-800 border border-slate-700
           text-indigo-400 hover:bg-slate-700 transition">
            Exportar CSV
          </button>
        </div>


        <!-- Nombre -->
        <div class="flex justify-between items-center">
          <h1 class="text-2xl font-bold text-indigo-400 mb-4">
            {{ datos?.nombre }}
          </h1>

          <!-- Badge -->
          <span class="text-xs px-2 py-1 rounded-full" :class="tipo === 'categoria'
            ? 'bg-indigo-700/40 text-indigo-300 border border-indigo-700/60'
            : 'bg-emerald-700/40 text-emerald-300 border border-emerald-700/60'">
            {{ tipo === 'categoria' ? 'Categoría' : 'Colección' }}
          </span>
        </div>



        <div v-if="tipo === 'categoria'" class="mb-6 p-4 rounded-xl border border-slate-800 bg-slate-900/40">
          <p class="text-slate-300 text-sm">Hechos totales:</p>
          <p class="text-indigo-400 text-2xl font-bold">
            {{ datos?.hechosTotales ?? 0 }}
          </p>
        </div>

        <div class="mb-6 p-4 rounded-xl border border-slate-800 bg-slate-900/40">
          <p class="text-slate-300 text-sm">Provincia mas reportada:</p>
          <p class="text-indigo-400 text-2xl font-bold">
            {{ datos?.estadisticasProvincias[0].provincia ?? "" }}
          </p>
        </div>


        <h2 class="text-white font-bold text-lg mb-3">Estadísticas por provincia</h2>

        <div class="overflow-x-auto rounded-xl border border-slate-800 bg-slate-900/40 mb-8">
          <table class="min-w-full text-sm">
            <thead class="bg-slate-800/60 text-slate-300">
              <tr>
                <th class="px-4 py-3 text-left font-semibold">Provincia</th>
                <th class="px-4 py-3 text-left font-semibold">Hechos</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="p in datos?.estadisticasProvincias || []" :key="p.provincia"
                class="border-t border-slate-800 hover:bg-slate-800/40 transition">
                <td class="px-4 py-3 text-white">{{ p.provincia }}</td>
                <td class="px-4 py-3 text-indigo-400 font-semibold">{{ p.cantidad }}</td>
              </tr>
            </tbody>
          </table>
        </div>




        <div v-if="tipo === 'categoria'">
          <h2 class="text-white font-bold text-lg mb-3">Estadísticas por hora</h2>

          <div class="overflow-x-auto rounded-xl border border-slate-800 bg-slate-900/40 mb-8">
            <table class="min-w-full text-sm">
              <thead class="bg-slate-800/60 text-slate-300">
                <tr>
                  <th class="px-4 py-3 text-left font-semibold">Hora</th>
                  <th class="px-4 py-3 text-left font-semibold">Hechos</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="h in datos?.estadisticasHoras || []" :key="h.hora"
                  class="border-t border-slate-800 hover:bg-slate-800/40 transition">
                  <td class="px-4 py-3 text-white">{{ h.hora }}</td>
                  <td class="px-4 py-3 text-indigo-400 font-semibold">{{ h.cantidad }}</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>


      </div>
    </div>
  </div>
</template>



<script setup>
import { ref, onMounted, computed } from "vue";
import { useRoute } from "vue-router";
import apiClient from "../api/clientEstadisticas";

const route = useRoute();

const datos = ref(null);
const tipo = ref(null); // 'categoria' | 'coleccion'
const titulo = ref("Estadísticas");

const exportarDetalleCSV = () => {
  const id = route.params.id;

  const path =
    tipo.value === "categoria"
      ? `/categorias/${id}`
      : `/colecciones/${id}`;

  window.open(
    `${window.config.STATISTICS_API_URL}${path}?formato=csv`,
    "_blank"
  );
};



onMounted(async () => {
  const id = route.params.id;
  const path = route.path;


  if (path.includes("/categorias/")) {
    tipo.value = "categoria";
    titulo.value = "Estadísticas de categoría";

    const res = await apiClient.get(`/categorias/${id}`);
    datos.value = res.data;
    console.log(datos.value);
  } else if (path.includes("/colecciones/")) {
    tipo.value = "coleccion";
    titulo.value = "Estadísticas de colección";

    const res = await apiClient.get(`/colecciones/${id}`);
    datos.value = res.data;
  }

});
</script>