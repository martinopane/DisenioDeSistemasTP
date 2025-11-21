<template>
  <div class="container mx-auto p-6">
    <h1 class="text-3xl font-extrabold mb-6 text-indigo-600 tracking-tight">
      Reportar Nuevo Hecho
    </h1>

    <div class="bg-white shadow-xl rounded-xl px-8 pt-6 pb-8 mb-4 grid grid-cols-1 md:grid-cols-2 gap-8 border border-gray-100">

      <div>
        <div class="mb-5">
          <label class="block text-slate-700 text-sm font-semibold mb-2">Título del suceso</label>
          <input
              v-model="form.titulo"
              class="shadow-sm bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-indigo-500 focus:border-indigo-500 block w-full p-2.5 transition-colors"
              type="text"
              placeholder="Ej: Inundación en Av. Córdoba"
          >
        </div>

        <div class="mb-5">
          <label class="block text-slate-700 text-sm font-semibold mb-2">Descripción detallada</label>
          <textarea
              v-model="form.descripcion"
              class="shadow-sm bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-indigo-500 focus:border-indigo-500 block w-full p-2.5 transition-colors"
              rows="4"
              placeholder="Describa qué pasó, daños observados, etc..."
          ></textarea>
        </div>

        <div class="grid grid-cols-2 gap-4 mb-5">
          <div>
            <label class="block text-slate-700 text-sm font-semibold mb-2">Fecha del Hecho</label>
            <input
                v-model="form.fechaHecho"
                class="shadow-sm bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-indigo-500 focus:border-indigo-500 block w-full p-2.5 transition-colors"
                type="date"
            >
          </div>
          <div>
            <label class="block text-slate-700 text-sm font-semibold mb-2">Categoría</label>
            <select
                v-model="form.categoriaNombre"
                class="shadow-sm bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-indigo-500 focus:border-indigo-500 block w-full p-2.5 transition-colors"
            >
              <option disabled value="">Seleccione una opción</option>
              <option value="Desastre Natural">Desastre Natural</option>
              <option value="Evento Social">Evento Social</option>
              <option value="Accidente">Accidente</option>
              <option value="Infraestructura">Infraestructura</option>
              <option value="Seguridad">Seguridad</option>
            </select>
          </div>
        </div>

        <div class="mb-6">
          <label class="block text-slate-700 text-sm font-semibold mb-2">Evidencia (Fotos/Videos)</label>
          <input
              @change="handleFileUpload"
              type="file"
              multiple
              class="block w-full text-sm text-slate-500 file:mr-4 file:py-2 file:px-4 file:rounded-full file:border-0 file:text-sm file:font-semibold file:bg-indigo-50 file:text-indigo-700 hover:file:bg-indigo-100 border border-gray-300 rounded-lg cursor-pointer bg-gray-50 focus:outline-none transition-colors"
          >
        </div>

        <div class="flex gap-4 mb-2 bg-indigo-50 p-3 rounded-lg border border-indigo-100">
          <div class="w-1/2">
            <label class="block text-xs font-bold text-indigo-600 uppercase">Latitud</label>
            <span class="text-slate-700 font-mono text-sm">{{ form.latitud ? form.latitud.toFixed(6) : 'Seleccione en mapa' }}</span>
          </div>
          <div class="w-1/2">
            <label class="block text-xs font-bold text-indigo-600 uppercase">Longitud</label>
            <span class="text-slate-700 font-mono text-sm">{{ form.longitud ? form.longitud.toFixed(6) : 'Seleccione en mapa' }}</span>
          </div>
        </div>

        <div v-if="form.latitud" class="mb-6 p-3 bg-blue-50 rounded-lg border border-blue-100 flex items-start gap-3 transition-all">
          <div class="mt-1 text-blue-500 flex-shrink-0">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z" />
            </svg>
          </div>
          <div>
            <span class="block text-xs font-bold text-blue-800 uppercase tracking-wide">Zona Detectada</span>
            <p v-if="cargandoDireccion" class="text-sm text-gray-500 italic animate-pulse">Consultando mapa...</p>
            <p v-else class="text-sm text-gray-700 font-medium leading-tight">{{ direccionEstimada }}</p>
          </div>
        </div>

        <div class="mt-2">
          <button
              @click="enviarFormulario"
              :disabled="enviando"
              class="w-full text-white bg-indigo-600 hover:bg-indigo-700 focus:ring-4 focus:outline-none focus:ring-indigo-300 font-bold rounded-lg text-sm px-5 py-3 text-center shadow-md transition-all transform hover:-translate-y-0.5 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {{ enviando ? 'Enviando...' : 'Registrar Hecho' }}
          </button>
        </div>
      </div>

      <div class="h-full min-h-[450px] relative rounded-xl overflow-hidden shadow-inner border border-gray-200">
        <div id="mapContainer" class="h-full w-full z-0"></div>

        <div v-if="buscandoUbicacion" class="absolute inset-0 bg-white/90 z-[500] flex flex-col items-center justify-center text-slate-600">
          <svg class="animate-spin h-8 w-8 text-indigo-600 mb-2" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
          <span class="font-medium">Detectando ubicación...</span>
        </div>

        <div v-if="!form.latitud && !buscandoUbicacion" class="absolute top-4 left-1/2 transform -translate-x-1/2 bg-slate-800/80 text-white px-4 py-2 rounded-full text-xs font-bold shadow-lg z-[400] pointer-events-none backdrop-blur-sm">
          📍 Haz clic en el mapa para marcar el lugar
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axiosClient from '../api/axiosClient'; // cliente autenticado
import axios from 'axios'; // cliente normal para cosas externas si hace falta
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';

// Iconos de Leaflet (fix común)
import iconRetina from 'leaflet/dist/images/marker-icon-2x.png';
import iconMarker from 'leaflet/dist/images/marker-icon.png';
import iconShadow from 'leaflet/dist/images/marker-shadow.png';

const config = window.config || {};

const form = ref({
  titulo: '', descripcion: '', fechaHecho: '', categoriaNombre: '', latitud: '', longitud: ''
});

const archivos = ref([]);
const enviando = ref(false);
const buscandoUbicacion = ref(true);
const direccionEstimada = ref(null);   // NUEVO
const cargandoDireccion = ref(false);  // NUEVO

let map = null;
let marker = null;

onMounted(async () => {
  await initMap();
});

const initMap = async () => {
  // Fix iconos
  delete L.Icon.Default.prototype._getIconUrl;
  L.Icon.Default.mergeOptions({
    iconRetinaUrl: iconRetina,
    iconUrl: iconMarker,
    shadowUrl: iconShadow
  });

  let lat = config.MAP_DEFAULT_LAT || -34.6037;
  let lng = config.MAP_DEFAULT_LON || -58.3816;
  let zoom = 12;

  if ("geolocation" in navigator) {
    try {
      const pos = await new Promise((resolve, reject) =>
          navigator.geolocation.getCurrentPosition(resolve, reject, { timeout: 5000 })
      );
      lat = pos.coords.latitude;
      lng = pos.coords.longitude;
      zoom = 15;
    } catch (e) { console.warn("Sin geolocalización"); }
  }
  buscandoUbicacion.value = false;

  map = L.map('mapContainer').setView([lat, lng], zoom);
  L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', { attribution: '&copy; OpenStreetMap' }).addTo(map);

  // EVENTO CLICK DEL MAPA (MODIFICADO)
  map.on('click', (e) => {
    form.value.latitud = e.latlng.lat;
    form.value.longitud = e.latlng.lng;

    if (marker) marker.setLatLng(e.latlng);
    else marker = L.marker(e.latlng).addTo(map);

    // Llamada a la función para obtener dirección
    obtenerDireccion(e.latlng.lat, e.latlng.lng);
  });
};


const obtenerDireccion = async (lat, lng) => {
  cargandoDireccion.value = true;
  direccionEstimada.value = "Buscando dirección...";
  try {
    // Ajusta la URL si usás prefijos distintos en tu proxy o API Gateway
    // Ejemplo: /api/ubicacion/lookup o http://localhost:8080/api/ubicacion/lookup
    const url = '/api/ubicacion/lookup';

    // Importante: Usamos axiosClient si la ruta requiere auth, o axios normal si es pública.
    // Como la creamos en HechoController publico, axios está bien.
    const respuesta = await axios.get(url, {
      params: { lat, lon: lng }
    });

    const { localidad, provincia, pais } = respuesta.data;
    const partes = [localidad, provincia, pais].filter(p => p && p !== 'Desconocido' && p !== 'Desconocida');

    if (partes.length > 0) {
      direccionEstimada.value = partes.join(', ');
    } else {
      direccionEstimada.value = 'Ubicación sin nombre detectado';
    }

  } catch (error) {
    console.error("Error geocoding:", error);
    direccionEstimada.value = "No se pudo determinar la dirección";
  } finally {
    cargandoDireccion.value = false;
  }
};

const handleFileUpload = (e) => { archivos.value = e.target.files; };

const enviarFormulario = async () => {
  if (!form.value.titulo || !form.value.latitud) return alert("Complete título y ubicación");
  enviando.value = true;

  const formData = new FormData();
  Object.keys(form.value).forEach(key => formData.append(key, form.value[key]));
  for (let file of archivos.value) formData.append('archivos', file);

  try {
    // CAMBIO CLAVE: Usamos axiosClient (que apunta al Agregador)
    // y la ruta estándar '/hechos'.
    await axiosClient.post('/hechos', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    });

    alert("¡Hecho registrado con éxito!");
    window.location.href = "/novedades";

  } catch (e) {
    console.error(e);
    const errorMsg = e.response?.data ? JSON.stringify(e.response.data) : e.message;
    alert("Error al guardar: " + errorMsg);
  } finally {
    enviando.value = false;
  }
};
</script>