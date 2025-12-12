<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-5xl mx-auto">

      <!-- Título -->
      <div class="mb-8 border-b border-slate-700 pb-4">
        <h1 class="text-3xl font-bold text-blue-400">Administración de Fuentes</h1>
        <p class="text-slate-400 text-sm mt-1">Gestionar datasets estáticos y fuentes proxy.</p>
      </div>

      <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">

        <!-- --------------------------------------------- -->
        <!-- CARGA DE DATASETS ESTÁTICOS -->
        <!-- --------------------------------------------- -->
        <div class="admin-card group">
          <div class="card-icon bg-blue-900/30 group-hover:bg-blue-600 text-blue-400 group-hover:text-white">
            <!-- Ícono carpeta + -->
            <svg xmlns="http://www.w3.org/2000/svg"
                 class="h-8 w-8" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M3 7a2 2 0 012-2h4l2 2h6a2 2 0 012 2v8a2 2 0 01-2 2H5a2 2 0 01-2-2V7z"/>
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M12 10v4m-2-2h4"/>
            </svg>
          </div>

          <h2 class="card-title group-hover:text-blue-400">Agregar Dataset CSV</h2>
          <p class="card-desc mb-4">Subir uno o más archivos CSV para incorporar hechos.</p>

          <input type="file" multiple accept=".csv"
                 class="border border-slate-600 bg-slate-800 p-2 rounded mb-4 w-full"
                 @change="onFilesSelected" />

          <button @click="uploadDatasets"
                  class="bg-blue-600 hover:bg-blue-700 px-4 py-2 rounded-lg font-semibold text-white transition">
            Subir Datasets
          </button>

          <p v-if="uploadMessage" class="text-sm mt-3 text-blue-300">{{ uploadMessage }}</p>
        </div>

        <!-- --------------------------------------------- -->
        <!-- LISTA DE DATASETS DISPONIBLES -->
        <!-- --------------------------------------------- -->
        <div class="admin-card group">
          <div class="card-icon bg-green-900/30 group-hover:bg-green-600 text-green-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg"
                class="h-8 w-8" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M4 6h16M4 10h16M4 14h10M4 18h10"/>
            </svg>
          </div>

          <h2 class="card-title group-hover:text-green-400">Datasets Disponibles</h2>
          <p class="card-desc mb-4">Listado de datasets ya cargados.</p>

          <div class="bg-slate-800 border border-slate-700 rounded-lg p-3 max-h-64 overflow-y-auto">
            <p v-if="datasets.length === 0" class="text-slate-500 text-sm">
              No hay datasets cargados.
            </p>

            <ul>
              <li v-for="file in datasets" :key="file"
                  class="py-1 border-b border-slate-700/60 text-sm flex justify-between">
                <span>{{ file }}</span>
              </li>
            </ul>
          </div>
        </div>

        <!-- --------------------------------------------- -->
        <!-- AGREGAR FUENTE PROXY -->
        <!-- --------------------------------------------- -->
        <div class="admin-card group">
          <div class="card-icon bg-purple-900/30 group-hover:bg-purple-600 text-purple-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg"
                 class="h-8 w-8" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                    d="M13 16h-1v-4h-1m1-4h.01M3 8l7.89 5.26a2 2 0 002.22 0L21 8m-9 13V10"/>
            </svg>
          </div>

          <h2 class="card-title group-hover:text-purple-400">Agregar Fuente Proxy</h2>
          <p class="card-desc mb-4">Registrar URLs de APIs externas.</p>

          <input v-model="newProxyUrl"
                 type="text"
                 placeholder="https://api.externos.org/hechos"
                 class="border border-slate-600 bg-slate-800 p-2 rounded mb-4 w-full" />

          <button @click="addProxy"
                  class="bg-purple-600 hover:bg-purple-700 px-4 py-2 rounded-lg font-semibold text-white transition">
            Registrar Proxy
          </button>

          <p v-if="proxyMessage" class="text-sm mt-3 text-purple-300">{{ proxyMessage }}</p>
        </div>

        <!-- --------------------------------------------- -->
        <!-- LISTA DE PROXIES -->
        <!-- --------------------------------------------- -->
        <div class="admin-card group">
          <div class="card-icon bg-yellow-900/30 group-hover:bg-yellow-600 text-yellow-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg"
                 class="h-8 w-8" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                    d="M17 8h2a2 2 0 012 2v6a2 2 0 01-2 2h-2m-4 0H7a2 2 0 01-2-2V6a2 2 0 012-2h6"/>
            </svg>
          </div>

          <h2 class="card-title group-hover:text-yellow-400">Fuentes Proxy Registradas</h2>
          <p class="card-desc mb-4">Listado de URLs registradas.</p>

          <ul class="bg-slate-800 border border-slate-700 rounded-lg p-3 max-h-64 overflow-y-auto text-sm">
            <li v-for="p in proxies" :key="p" class="py-1 border-b border-slate-700/60">
              {{ p }}
            </li>
          </ul>
        </div>

      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import axios from "axios";
import apiClient from "../api/clientEstatica";

const datasets = ref([]);
const filesToUpload = ref([]);
const uploadMessage = ref("");

const proxies = ref([]);
const newProxyUrl = ref("");
const proxyMessage = ref("");

// ----------------------------
// Cargar lista de datasets
// ----------------------------
async function loadDatasets() {
  const res = await apiClient.get("datasets/");
  datasets.value = res.data;
}

// ----------------------------
// Subir datasets CSV
// ----------------------------
function onFilesSelected(e) {
  filesToUpload.value = Array.from(e.target.files);
}

async function uploadDatasets() {
  if (filesToUpload.value.length === 0) {
    uploadMessage.value = "Seleccioná al menos un archivo CSV.";
    return;
  }

  const form = new FormData();
  filesToUpload.value.forEach(f => form.append("archivos", f));

  try {
    const resp = await apiClient.post("datasets", form, {
      headers: { "Content-Type": "multipart/form-data" }
    });
    uploadMessage.value = "Carga exitosa.";
    loadDatasets();
  } catch (err) {
    uploadMessage.value = "Error al subir los datasets.";
  }
}

// ----------------------------
// Fuentes Proxy (simples, en memoria)
// ----------------------------
function addProxy() {
  if (!newProxyUrl.value.trim()) return;

  proxies.value.push(newProxyUrl.value.trim());
  proxyMessage.value = "Fuente proxy agregada.";
  newProxyUrl.value = "";
}

onMounted(loadDatasets);
</script>

<style scoped>
.admin-card {
  @apply bg-slate-800 p-6 rounded-xl border border-slate-700 cursor-pointer transition-all hover:shadow-lg hover:shadow-indigo-500/10 h-full;
}
.card-icon {
  @apply p-3 rounded-lg transition-colors flex items-center justify-center w-14 h-14 mb-4;
}
.card-title {
  @apply text-xl font-bold text-white transition-colors mb-2;
}
.card-desc {
  @apply text-slate-400 text-sm;
}
</style>
