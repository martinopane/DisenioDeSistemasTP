<template>
  <div class="relative w-full flex-grow bg-gray-200" style="height: calc(100vh - 64px);">

    <div id="map" class="w-full h-full z-0"></div>

    <div class="absolute top-4 right-4 z-[400] w-80 flex flex-col gap-2">

      <div class="relative shadow-xl rounded-lg">
        <input
            v-model="busqueda"
            type="text"
            placeholder="Buscar hechos..."
            class="w-full bg-slate-800 text-white placeholder-slate-400 pl-10 pr-4 py-3 rounded-lg border border-slate-700 focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent shadow-sm transition-all"
        />
        <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
          <svg class="h-5 w-5 text-slate-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
          </svg>
        </div>
        <button
            v-if="busqueda"
            @click="busqueda = ''"
            class="absolute inset-y-0 right-0 pr-3 flex items-center text-slate-400 hover:text-white cursor-pointer"
        >
          <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
          </svg>
        </button>
      </div>

      <transition name="fade">
        <div v-if="busqueda && resultadosFiltrados.length > 0" class="bg-slate-800 rounded-lg shadow-xl border border-slate-700 overflow-hidden max-h-60 overflow-y-auto">
          <ul>
            <li
                v-for="hecho in resultadosFiltrados"
                :key="hecho.id"
                @click="volarAlHecho(hecho)"
                class="px-4 py-3 hover:bg-slate-700 cursor-pointer border-b border-slate-700 last:border-0 transition-colors flex items-center gap-3"
            >
              <svg class="h-4 w-4 text-indigo-400 flex-shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z" />
              </svg>
              <div>
                <p class="text-sm font-medium text-white">{{ hecho.titulo }}</p>
                <p class="text-xs text-slate-400 truncate">Lat: {{ hecho.latitud.toFixed(4) }}, Lon: {{ hecho.longitud.toFixed(4) }}</p>
              </div>
            </li>
          </ul>
        </div>
      </transition>

      <div v-if="busqueda && resultadosFiltrados.length === 0" class="bg-slate-800 px-4 py-3 rounded-lg shadow-xl border border-slate-700 text-sm text-slate-400">
        No se encontraron resultados.
      </div>

    </div>

    <div v-if="error" class="absolute bottom-10 left-1/2 transform -translate-x-1/2 z-[400] bg-red-900/90 border border-red-700 text-white px-6 py-3 rounded-full shadow-lg backdrop-blur-sm">
      {{ error }}
    </div>

  </div>
</template>

<script setup>
import { onMounted, ref, computed } from 'vue';
import apiClient from '../api/axiosClient';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';

// Assets de Leaflet
import iconRetinaUrl from 'leaflet/dist/images/marker-icon-2x.png';
import iconUrl from 'leaflet/dist/images/marker-icon.png';
import shadowUrl from 'leaflet/dist/images/marker-shadow.png';

// Estado
const mapInstance = ref(null); // Guardamos la instancia del mapa
const hechos = ref([]); // Lista completa de hechos
const busqueda = ref(""); // Texto del input
const error = ref(null);
const markersMap = new Map(); // Para guardar referencia HechoID -> MarcadorLeaflet

// Lógica de Filtrado (Buscador Cliente)
const resultadosFiltrados = computed(() => {
  if (!busqueda.value) return [];
  const termino = busqueda.value.toLowerCase();
  return hechos.value.filter(h =>
      h.titulo && h.titulo.toLowerCase().includes(termino)
  ).slice(0, 5); // Limitamos a 5 resultados para no saturar
});

// Acción al hacer clic en un resultado
const volarAlHecho = (hecho) => {
  if (!mapInstance.value || !hecho.latitud || !hecho.longitud) return;

  // 1. Volar a la ubicación (Animación suave)
  mapInstance.value.flyTo([hecho.latitud, hecho.longitud], 16, {
    duration: 1.5 // Segundos
  });

  // 2. Abrir el popup correspondiente
  // Buscamos el marcador en nuestro mapa de referencias
  // (Usamos lat+lon como clave simple si no hay ID único confiable, o el índice)
  const key = `${hecho.latitud}-${hecho.longitud}`;
  const marker = markersMap.get(key);
  if (marker) {
    marker.openPopup();
  }

  // 3. Limpiar búsqueda (opcional)
  // busqueda.value = '';
};

onMounted(async () => {
  // Inicializar Mapa
  const map = L.map('map', { zoomControl: false }).setView([-34.6037, -58.3816], 5);
  L.control.zoom({ position: 'bottomright' }).addTo(map); // Zoom abajo a la derecha
  mapInstance.value = map;

  L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    attribution: '&copy; OpenStreetMap'
  }).addTo(map);

  // Fix iconos
  const DefaultIcon = L.icon({
    iconUrl: iconUrl, iconRetinaUrl: iconRetinaUrl, shadowUrl: shadowUrl,
    iconSize: [25, 41], iconAnchor: [12, 41], popupAnchor: [1, -34], shadowSize: [41, 41]
  });
  L.Marker.prototype.options.icon = DefaultIcon;

  // Cargar Datos
  try {
    const response = await apiClient.get('/hechos/mapa');
    hechos.value = response.data;

    // Dibujar marcadores
    if (Array.isArray(hechos.value)) {
      hechos.value.forEach(h => {
        if (h.latitud && h.longitud) {
          const marker = L.marker([h.latitud, h.longitud]).addTo(map);

          // Popup lindo con Tailwind dentro
          const popupContent = `
            <div class="text-slate-800 min-w-[150px]">
              <h3 class="font-bold text-base mb-1">${h.titulo || 'Hecho sin título'}</h3>
              <span class="text-xs bg-indigo-100 text-indigo-700 px-2 py-1 rounded-full">Histórico</span>
            </div>
          `;
          marker.bindPopup(popupContent);

          // Guardar referencia para poder abrirlo desde el buscador
          markersMap.set(`${h.latitud}-${h.longitud}`, marker);
        }
      });
    }
  } catch (e) {
    console.error("Error API:", e);
    error.value = "Error de conexión con el servidor de datos.";
  }
});
</script>

<style>
/* Animación para el dropdown */
.fade-enter-active, .fade-leave-active { transition: opacity 0.2s; }
.fade-enter-from, .fade-leave-to { opacity: 0; }

/* Forzamos z-index bajo en el mapa para que el buscador flote encima */
#map { z-index: 0; }

/* Personalización del popup de Leaflet para que combine con Dark Mode */
.leaflet-popup-content-wrapper {
  border-radius: 0.5rem;
  box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1);
}
</style>