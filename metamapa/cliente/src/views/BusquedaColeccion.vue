<template>
  <div class="bg-[#0f172a] min-h-screen flex flex-col md:flex-row justify-center font-sans text-slate-300">

    <aside
      class="w-full md:w-1/4 p-6 border-r border-slate-800 bg-[#0f172a] md:h-screen md:sticky md:top-0 overflow-y-auto">
      <h2 class="text-xl font-bold text-white mb-8 flex items-center gap-2">
        <svg class="w-5 h-5 text-indigo-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
            d="M3 4a1 1 0 011-1h16a1 1 0 011 1v2.586a1 1 0 01-.293.707l-6.414 6.414a1 1 0 00-.293.707V17l-4 4v-6.586a1 1 0 00-.293-.707L3.293 7.293A1 1 0 013 6.586V4z">
          </path>
        </svg>
        Filtros Avanzados
      </h2>

      <div class="space-y-6">

        <div class="group">
          <label class="block text-indigo-400 text-xs font-bold uppercase mb-2 tracking-wider">Categoría</label>
          <div class="relative">
            <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <svg class="h-4 w-4 text-slate-500 group-focus-within:text-indigo-500 transition-colors" fill="none"
                viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                  d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A1.994 1.994 0 013 12V7a4 4 0 014-4z" />
              </svg>
            </div>
            <input v-model="filtros.categoria" type="text" placeholder="Ej: Incendio, Robo..."
              class="w-full bg-slate-900 border border-slate-700 rounded-lg py-2.5 pl-10 pr-3 text-white focus:ring-1 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all placeholder-slate-600 shadow-sm text-sm">
          </div>
        </div>

        <div class="group relative">
          <label class="block text-indigo-400 text-xs font-bold uppercase mb-2 tracking-wider">Provincia / Zona</label>
          <div class="relative">
            <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <svg class="h-4 w-4 text-slate-500 group-focus-within:text-indigo-500 transition-colors" fill="none"
                viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                  d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
              </svg>
            </div>
            <input v-model="filtros.provincia" @input="buscarSugerencias" list="provincias-lista" type="text"
              placeholder="Escribe para buscar..."
              class="w-full bg-slate-900 border border-slate-700 rounded-lg py-2.5 pl-10 pr-3 text-white focus:ring-1 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all placeholder-slate-600 shadow-sm text-sm"
              autocomplete="off">
            <datalist id="provincias-lista">
              <option v-for="sug in sugerenciasProvincias" :key="sug" :value="sug"></option>
            </datalist>
          </div>
        </div>

        <div class="group">
          <label class="block text-indigo-400 text-xs font-bold uppercase mb-2 tracking-wider">Fuente de Datos</label>
          <div class="relative">
            <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <svg class="h-4 w-4 text-slate-500" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                  d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
              </svg>
            </div>
            <select v-model="seleccionFuente"
              class="w-full bg-slate-900 border border-slate-700 rounded-lg py-2.5 pl-10 pr-8 text-white focus:ring-1 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all shadow-sm text-sm appearance-none cursor-pointer">
              <option value="">Todas las fuentes</option>
              <option value="FUENTE_DINAMICA">Fuente Dinámica (Usuarios)</option>
              <option value="DATASET">Datasets</option>
              <option value="API_VIVO">APIs en vivo</option>
              <option value="PROXY">Proxy</option>
            </select>
            <div class="absolute inset-y-0 right-0 flex items-center px-2 pointer-events-none">
              <svg class="w-4 h-4 text-slate-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path>
              </svg>
            </div>
          </div>
        </div>

        <div class="flex items-center pt-2 pl-1">
          <label class="flex items-center gap-3 cursor-pointer group select-none">
            <input v-model="filtros.soloRegistrados" type="checkbox"
              class="peer h-4 w-4 cursor-pointer appearance-none rounded border border-slate-600 bg-slate-800 transition-all checked:border-indigo-500 checked:bg-indigo-500 hover:border-indigo-400">
            <svg
              class="pointer-events-none absolute left-1/2 top-1/2 -translate-x-1/2 -translate-y-1/2 text-white opacity-0 peer-checked:opacity-100 w-3 h-3"
              viewBox="0 0 14 14" fill="none">
              <path d="M3 8L6 11L11 3.5" stroke="currentColor" stroke-width="2" stroke-linecap="round"
                stroke-linejoin="round" />
            </svg>
            <span class="text-sm text-slate-300 group-hover:text-indigo-300 transition-colors">Solo usuarios
              registrados</span>
          </label>
        </div>

        <div class="pt-4">
          <label class="block text-indigo-400 text-xs font-bold uppercase mb-3 tracking-wider flex items-center gap-2">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"></path>
            </svg>
            Fecha del Hecho
          </label>
          <div class="bg-slate-900/50 rounded-lg border border-slate-800 p-3 space-y-3">
            <div>
              <span class="text-[10px] text-slate-500 uppercase font-bold mb-1 block">Fecha Inicio</span>
              <input v-model="filtros.fechaAcontecimientoDesde" type="date"
                class="w-full bg-slate-800 border border-slate-700 rounded p-2 text-white text-sm focus:border-indigo-500 outline-none">
            </div>
            <div>
              <span class="text-[10px] text-slate-500 uppercase font-bold mb-1 block">Fecha Fin</span>
              <input v-model="filtros.fechaAcontecimientoHasta" type="date"
                class="w-full bg-slate-800 border border-slate-700 rounded p-2 text-white text-sm focus:border-indigo-500 outline-none">
            </div>
          </div>
        </div>

        <hr class="border-slate-800 my-6">

        <div class="space-y-3">
          <button @click="buscar"
            class="w-full bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-2.5 px-4 rounded-lg shadow-lg hover:shadow-indigo-500/30 transition-all flex justify-center items-center gap-2">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path>
            </svg>
            Buscar Hechos
          </button>
          <button @click="limpiarFiltros"
            class="w-full text-slate-500 hover:text-slate-300 text-xs py-1 transition flex justify-center gap-1">Limpiar
            filtros</button>
          <button @click="$router.push('/feed')"
            class="w-full border border-slate-700 hover:border-slate-500 text-slate-400 hover:text-white text-xs py-2 rounded-lg transition-colors mt-4">←
            Volver a Novedades</button>
        </div>
      </div>
    </aside>

    <main class="w-full md:w-2/4 min-h-screen border-r border-slate-800 relative bg-[#0f172a]">
      <div
        class="sticky top-0 z-30 bg-[#0f172a]/95 backdrop-blur-md border-b border-slate-800 px-6 py-4 flex justify-between items-center shadow-md">
        <div>
          <h2 class="text-lg font-bold text-white">Resultados de búsqueda</h2>
          <p class="text-xs text-slate-500" v-if="!cargando && hechos.length > 0">Se encontraron {{ hechos.length }}
            coincidencias</p>
        </div>
        <span v-if="hechos.length > 0"
          class="text-xs bg-indigo-500/10 text-indigo-300 px-2 py-1 rounded border border-indigo-500/20 font-mono">{{
            hechos.length }}</span>
      </div>

      <div v-if="cargando" class="p-12 flex flex-col items-center justify-center min-h-[50vh]">
        <div class="animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-indigo-500 mb-4"></div>
        <p class="text-slate-500 text-sm animate-pulse">Filtrando información...</p>
      </div>

      <div v-else-if="hechos.length === 0"
        class="p-12 text-center text-slate-500 flex flex-col items-center justify-center min-h-[50vh]">
        <svg class="w-12 h-12 mb-4 text-slate-700" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5"
            d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
        </svg>
        <p class="text-base font-medium text-slate-400">No se encontraron resultados</p>
        <p class="text-xs mt-1 text-slate-600">Intenta suavizar los filtros de búsqueda.</p>
      </div>

      <div v-else>
        <article v-for="hecho in hechos" :key="hecho.id"
          class="p-5 border-b border-slate-800 hover:bg-slate-800/40 transition cursor-pointer group">
          <div class="flex gap-4">
            <div class="flex-shrink-0 pt-1">
              <div
                :class="(hecho.contribuyente || hecho.origen === 'CONTRIBUYENTE') ? 'bg-indigo-600 text-white shadow-lg' : 'bg-slate-700 text-slate-400'"
                class="h-10 w-10 rounded-full flex items-center justify-center transition-all group-hover:scale-105 overflow-hidden">

                <span v-if="hecho.contribuyente" class="font-bold text-xs uppercase">
                  {{ hecho.contribuyente.nombre ? hecho.contribuyente.nombre.charAt(0) : 'U' }}
                </span>
                <svg v-else class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                    d="M4 7v10c0 2.21 3.582 4 8 4s8-1.79 8-4V7M4 7c0 2.21 3.582 4 8 4s8-1.79 8-4M4 7c0-2.21 3.582-4 8-4s8 1.79 8 4m0 5c0 2.21-3.582 4-8 4s-8-1.79-8-4" />
                </svg>
              </div>
            </div>

            <div class="flex-grow">
              <div class="flex items-center gap-2 mb-1 flex-wrap">

                <span class="font-bold text-white text-sm">
                  <span v-if="hecho.autor">{{ hecho.autor }}</span>
                  <span v-else-if="hecho.contribuyente">{{ hecho.contribuyente.nombre }} {{ hecho.contribuyente.apellido
                  }}</span>
                  <span v-else>@{{ hecho.origen }}</span>
                </span>

                <span v-if="hecho.categoria"
                  class="text-[10px] bg-slate-700 text-slate-200 px-2 py-0.5 rounded border border-slate-600 uppercase tracking-wider font-semibold">
                  {{ hecho.categoria.nombre || hecho.categoria }}
                </span>

                <span v-if="hecho.anonimo"
                  class="text-[10px] bg-slate-600 text-slate-300 px-1.5 py-0.5 rounded border border-slate-500 uppercase tracking-wider font-bold">
                  Anónimo
                </span>

                <span v-if="hecho.fuente && hecho.fuente.nombre"
                  class="text-[10px] bg-emerald-500/20 text-emerald-300 px-1.5 py-0.5 rounded border border-emerald-500/30 uppercase tracking-wider font-bold">
                  {{ hecho.fuente.nombre }}
                </span>

                <span class="text-slate-500 text-xs ml-auto font-mono">{{ formatearFecha(hecho.fechaHecho) }}</span>
              </div>

              <h3 class="text-white font-semibold text-base mb-1 group-hover:text-indigo-300 transition-colors">{{
                hecho.titulo }}</h3>
              <p class="text-slate-400 text-sm mb-2 leading-relaxed line-clamp-2">{{ hecho.descripcion }}</p>

              <div v-if="hecho.ubicacion" class="text-xs text-slate-500 flex items-center gap-1 mt-2">
                <svg class="h-3 w-3 text-slate-600" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                    d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
                </svg>
                <span>{{ hecho.ubicacion.provincia || 'Ubicación desconocida' }}</span>
                <span v-if="hecho.ubicacion.localidad" class="text-slate-600">• {{ hecho.ubicacion.localidad }}</span>
              </div>
            </div>
          </div>
        </article>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import apiClient from '../api/axiosClient';
import { useRoute } from 'vue-router';

const hechos = ref([]);
const cargando = ref(false);
const sugerenciasProvincias = ref([]);
const route = useRoute();

// Filtros
const seleccionFuente = ref(""); // Value del dropdown
const filtros = ref({
  categoria: '',
  provincia: '',
  soloRegistrados: false, // Checkbox independiente
  fechaAcontecimientoDesde: '',
  fechaAcontecimientoHasta: ''
});

const buscarSugerencias = async () => {
  const texto = filtros.value.provincia;
  if (!texto || texto.length < 2) { sugerenciasProvincias.value = []; return; }
  try {
    const res = await apiClient.get('/ubicaciones/sugerencias', { params: { q: texto } });
    sugerenciasProvincias.value = res.data;
  } catch (e) { console.error(e); }
};


const buscar = async () => {
  cargando.value = true;
  try {

    const query = `
query HechosDeColeccion(
  $handle: String!,
  $cat: String,
  $prov: String,
  $fDesde: String,
  $fHasta: String
) {
  coleccion(handle: $handle) {
    nombre
    hechos(
      categoria: $cat
      provincia: $prov
      fechaDesde: $fDesde
      fechaHasta: $fHasta
    ) {
      id
      titulo
      descripcion
      fechaHecho
      autor
      anonimo
      origen
      categoria { nombre }
      ubicacion { provincia localidad }
      contribuyente { nombre apellido }
      fuente { nombre }
    }
  }
}
`;


    // 2. VARIABLES
    const variables = {
      handle: route.params.handle, // ej: "incendios-2024"
      cat: filtros.value.categoria || null,
      prov: filtros.value.provincia || null,
      fDesde: filtros.value.fechaAcontecimientoDesde || null,
      fHasta: filtros.value.fechaAcontecimientoHasta || null
    };


    // Mapeo del Select a variables de GraphQL
    if (seleccionFuente.value === 'FUENTE_DINAMICA') {
      variables.origen = 'CONTRIBUYENTE';
    } else if (seleccionFuente.value === 'DATASET') {
      variables.origen = 'DATASET';
    }

    // 3. PETICIÓN
    const res = await apiClient.post('/graphql', { query, variables });

    hechos.value = res.data.data?.coleccion?.hechos || [];


    if (res.data.errors) {
      console.error("Errores GraphQL:", res.data.errors);
      hechos.value = [];
    } else {
      let data = res.data.data.hechos || [];

      // Filtro visual extra para Datasets (mismo fix que te había gustado)
      if (seleccionFuente.value === 'FUENTE_DINAMICA') {
        data = data.filter(h => h.origen === 'CONTRIBUYENTE');
      }
      hechos.value = data;
    }

  } catch (e) {
    console.error("Error buscando:", e);
  } finally {
    cargando.value = false;
  }
};

const limpiarFiltros = () => {
  filtros.value = { categoria: '', provincia: '', soloRegistrados: false, fechaAcontecimientoDesde: '', fechaAcontecimientoHasta: '' };
  seleccionFuente.value = "";
  buscar();
};

const formatearFecha = (fecha) => {
  if (!fecha) return '';
  return new Date(fecha).toLocaleDateString('es-AR', { year: 'numeric', month: 'short', day: 'numeric' });
};

onMounted(() => { buscar(); });
</script>