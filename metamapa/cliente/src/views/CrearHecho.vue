<template>
  <div class="min-h-screen bg-slate-900 text-white p-6 relative" @click="cerrarSugerencias">

    <transition name="slide-fade">
      <div v-if="notificacion.visible"
           :class="['fixed top-5 left-1/2 -translate-x-1/2 z-[2000] px-6 py-4 rounded-lg shadow-2xl flex items-center gap-3 min-w-[350px]',
                    notificacion.tipo === 'error' ? 'bg-red-600' : 'bg-emerald-600']">
        <span class="text-2xl">{{ notificacion.tipo === 'error' ? '❌' : '✅' }}</span>
        <div>
          <h4 class="font-bold text-sm uppercase tracking-wider">{{ notificacion.titulo }}</h4>
          <p class="text-sm text-white/90">{{ notificacion.mensaje }}</p>
        </div>
        <button @click="notificacion.visible = false" class="ml-auto text-white/50 hover:text-white">✕</button>
      </div>
    </transition>

    <div class="max-w-6xl mx-auto relative">
      <h1 class="text-3xl font-bold mb-6 text-indigo-400">Publicar Nuevo Hecho</h1>

      <div class="grid grid-cols-1 lg:grid-cols-2 gap-8">

        <form @submit.prevent="submitHecho" class="space-y-6 bg-slate-800 p-6 rounded-lg shadow-lg border border-slate-700 h-fit">

          <div>
            <label class="block text-sm font-medium text-slate-400 mb-1">Título</label>
            <input v-model="form.titulo" type="text" required
                   class="w-full bg-slate-900 border border-slate-600 rounded p-2 focus:border-indigo-500 outline-none text-white placeholder-slate-500 transition-colors"
                   placeholder="Ej: Inundación en el centro" />
          </div>

          <div class="grid grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-slate-400 mb-1">Fecha del Suceso</label>
              <input v-model="form.fecha" type="date" required
                     class="w-full bg-slate-900 border border-slate-600 rounded p-2 focus:border-indigo-500 outline-none text-white transition-colors" />
            </div>

            <div class="relative">
              <label class="block text-sm font-medium text-slate-400 mb-1">Categoría</label>
              <input
                  v-model="form.categoria"
                  @input="onInputCategoria"
                  type="text"
                  required
                  class="w-full bg-slate-900 border border-slate-600 rounded p-2 focus:border-indigo-500 outline-none text-white placeholder-slate-500 transition-colors"
                  placeholder="Ej: Inundación, Choque..."
                  autocomplete="off"
              />

              <transition name="fade">
                <div v-if="categoriasSugeridas.length > 0" class="absolute z-50 w-full mt-1 bg-slate-800 border border-slate-600 rounded-lg shadow-xl max-h-40 overflow-y-auto">
                  <ul>
                    <li v-for="(cat, index) in categoriasSugeridas" :key="index"
                        @click="seleccionarCategoria(cat)"
                        class="px-3 py-2 hover:bg-indigo-600/30 cursor-pointer text-sm text-slate-200 border-b border-slate-700 last:border-0 transition-colors">
                      {{ cat }}
                    </li>
                  </ul>
                </div>
              </transition>
            </div>
          </div>

          <div class="bg-slate-900/50 p-4 rounded-lg border border-slate-600 relative">
            <div class="flex justify-between items-center mb-3">
              <h3 class="text-lg font-semibold text-indigo-300">Ubicación</h3>
              <button type="button" @click="detectarUbicacion"
                      class="text-xs flex items-center gap-1 bg-indigo-900 hover:bg-indigo-800 text-indigo-200 px-3 py-1.5 rounded-full border border-indigo-700 transition active:scale-95">
                <span v-if="obteniendoUbicacion" class="animate-spin">⌛</span>
                <span v-else>📍</span>
                {{ obteniendoUbicacion ? 'Detectando...' : 'Usar mi GPS' }}
              </button>
            </div>

            <div class="mb-4 relative" @click.stop>
              <label class="block text-xs text-slate-400 mb-1">Buscar Ciudad / Provincia / Dirección</label>
              <div class="relative">
                <input
                    v-model="busquedaInput"
                    @input="onInputBusqueda"
                    @focus="onInputBusqueda"
                    type="text"
                    class="w-full bg-slate-800 border border-slate-600 rounded-lg p-3 text-sm text-white focus:ring-2 focus:ring-indigo-500 pl-10"
                    placeholder="Empieza a escribir..."
                />
                <div class="absolute left-3 top-3 text-slate-400">
                  <span v-if="buscando" class="animate-spin block">↻</span>
                  <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path></svg>
                </div>
                <button v-if="busquedaInput" @click="limpiarBusqueda" class="absolute right-3 top-3 text-slate-500 hover:text-white">✕</button>
              </div>

              <transition name="fade">
                <div v-if="resultados.length > 0" class="absolute z-50 w-full mt-1 bg-slate-800 border border-slate-600 rounded-lg shadow-2xl max-h-60 overflow-y-auto">
                  <ul>
                    <li v-for="(item, index) in resultados" :key="index"
                        @click="seleccionarUbicacion(item)"
                        class="p-3 hover:bg-indigo-600/30 cursor-pointer text-xs border-b border-slate-700 last:border-0 transition-colors flex flex-col group">
                      <span class="font-bold text-indigo-300 group-hover:text-indigo-200">{{ item.address?.city || item.address?.town || item.address?.village || item.address?.state }}</span>
                      <span class="text-slate-400 truncate">{{ item.display_name }}</span>
                    </li>
                  </ul>
                </div>
              </transition>
            </div>

            <div class="grid grid-cols-3 gap-2 mb-2">
              <div class="bg-slate-800 p-2 rounded border border-slate-700">
                <span class="block text-[10px] text-slate-500 uppercase font-bold">País</span>
                <span class="text-sm text-indigo-200 truncate block" :title="form.pais">{{ form.pais || '-' }}</span>
              </div>
              <div class="bg-slate-800 p-2 rounded border border-slate-700">
                <span class="block text-[10px] text-slate-500 uppercase font-bold">Provincia</span>
                <span class="text-sm text-indigo-200 truncate block" :title="form.provincia">{{ form.provincia || '-' }}</span>
              </div>
              <div class="bg-slate-800 p-2 rounded border border-slate-700">
                <span class="block text-[10px] text-slate-500 uppercase font-bold">Localidad</span>
                <span class="text-sm text-indigo-200 truncate block" :title="form.localidad">{{ form.localidad || '-' }}</span>
              </div>
            </div>

            <div class="flex justify-end items-center gap-2 mt-2">
              <span class="w-2 h-2 rounded-full" :class="form.lat ? 'bg-green-500 animate-pulse' : 'bg-red-500'"></span>
              <span class="text-[10px] font-mono text-slate-400 bg-slate-900 px-2 py-1 rounded border border-slate-700">
                {{ form.lat ? `Lat: ${form.lat.toFixed(6)} | Lon: ${form.lon.toFixed(6)}` : 'Ubicación pendiente' }}
              </span>
            </div>
          </div>

          <div>
            <label class="block text-sm font-medium text-slate-400 mb-1">Descripción</label>
            <textarea v-model="form.resumen" rows="4" required
                      class="w-full bg-slate-900 border border-slate-600 rounded p-2 focus:border-indigo-500 outline-none text-white placeholder-slate-500 transition-colors"
                      placeholder="Describe detalladamente lo sucedido..."></textarea>
          </div>

          <div>
            <label class="block text-sm font-medium text-slate-400 mb-1">Evidencias (Fotos/Videos)</label>
            <div class="border-2 border-dashed border-slate-600 rounded-lg p-4 hover:border-indigo-500 transition-colors text-center cursor-pointer relative">
              <input type="file" multiple @change="handleFileUpload"
                     class="absolute inset-0 w-full h-full opacity-0 cursor-pointer"/>
              <div class="text-slate-400 text-sm">
                <span v-if="form.archivos.length === 0">Arrastra archivos o haz clic aquí</span>
                <span v-else class="text-indigo-400 font-bold">{{ form.archivos.length }} archivo(s) seleccionado(s)</span>
              </div>
            </div>
          </div>

          <div v-if="userStore.isAuthenticated" class="flex items-center gap-2 bg-slate-900/50 p-3 rounded border border-slate-600">
            <input
                type="checkbox"
                id="checkAnonimo"
                v-model="form.anonimo"
                class="w-4 h-4 text-indigo-600 rounded focus:ring-indigo-500 bg-slate-700 border-slate-500 accent-indigo-600"
            >
            <label for="checkAnonimo" class="text-sm text-slate-300 cursor-pointer select-none">
              Publicar como anónimo (Ocultar mi usuario: <strong class="text-indigo-400">{{ userStore.user?.nombre || userStore.user?.username }}</strong>)
            </label>
          </div>

          <button type="submit" :disabled="loading || !form.lat"
                  class="w-full bg-indigo-600 hover:bg-indigo-700 disabled:bg-slate-700 text-white font-bold py-3 px-4 rounded-lg shadow-lg transition-all transform active:scale-95 flex justify-center items-center gap-2">
            <span v-if="loading" class="animate-spin rounded-full h-5 w-5 border-2 border-white border-t-transparent"></span>
            {{ loading ? 'Publicando...' : 'Publicar Hecho' }}
          </button>
        </form>

        <div class="h-[500px] lg:h-[800px] bg-slate-800 rounded-xl overflow-hidden relative border border-slate-700 shadow-2xl">
          <div id="mapContainer" class="absolute inset-0 z-0 bg-slate-900"></div>

          <div class="absolute bottom-6 left-6 z-[999] bg-slate-900/90 p-4 rounded-xl border border-slate-600 shadow-xl max-w-xs backdrop-blur-md">
            <p class="text-sm text-indigo-400 font-bold mb-1 flex items-center gap-2">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
              Instrucciones
            </p>
            <p class="text-xs text-slate-300 leading-relaxed">
              1. Usa el <strong>buscador inteligente</strong> o el botón de <strong>GPS</strong>.<br>
              2. Ajusta la posición haciendo <strong>clic en el mapa</strong>.<br>
              3. Completa el formulario y publica.
            </p>
          </div>
        </div>

      </div>
    </div>

    <div v-if="modalLoginVisible" class="fixed inset-0 z-[3000] flex items-center justify-center p-4 bg-slate-900/80 backdrop-blur-sm transition-opacity animate-fade-in">
      <div class="bg-white rounded-xl shadow-2xl w-full max-w-sm p-6 transform transition-all scale-100 text-center">
        <div class="mx-auto flex items-center justify-center h-12 w-12 rounded-full bg-indigo-100 mb-4">
          <svg class="h-6 w-6 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" />
          </svg>
        </div>
        <h3 class="text-lg font-bold text-slate-900 mb-2">Acceso Restringido</h3>
        <p class="text-sm text-slate-500 mb-6 leading-relaxed">
          Para garantizar la calidad de la información, solo los usuarios  pueden reportar nuevos sucesos, pero tranquilo puedes elegir luego publicar anonimamente.
        </p>
        <div class="flex flex-col sm:flex-row gap-3 justify-center">
          <button @click="volverAlFeed" class="px-4 py-2 text-slate-600 bg-slate-100 hover:bg-slate-200 rounded-lg text-sm font-medium transition-colors">
            Cancelar
          </button>
          <button @click="irALogin" class="px-4 py-2 text-white bg-indigo-600 hover:bg-indigo-700 rounded-lg text-sm font-medium transition-colors shadow-sm flex items-center justify-center gap-2">
            Iniciar Sesión
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 5l7 7m0 0l-7 7m7-7H3"></path></svg>
          </button>
        </div>
      </div>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import axios from 'axios';
import apiClient from '../api/axiosClient';
import { useRouter } from 'vue-router';
import { userStore } from '../stores/userStore';

import iconUrl from 'leaflet/dist/images/marker-icon.png';
import shadowUrl from 'leaflet/dist/images/marker-shadow.png';
import iconRetinaUrl from 'leaflet/dist/images/marker-icon-2x.png';

const fixLeafletIcons = () => {
  delete L.Icon.Default.prototype._getIconUrl;
  L.Icon.Default.mergeOptions({ iconRetinaUrl, iconUrl, shadowUrl });
};
fixLeafletIcons();

const router = useRouter();
const modalLoginVisible = ref(false);

const irALogin = () => {
  router.push('/login');
};

const volverAlFeed = () => {
  router.push('/novedades');
};

const form = reactive({
  titulo: '',
  resumen: '',
  fecha: new Date().toISOString().split('T')[0],
  categoria: '',
  lat: null,
  lon: null,
  pais: '',
  provincia: '',
  localidad: '',
  archivos: [],
  anonimo: false
});

// --- LÓGICA DE CATEGORÍAS AGREGADA ---
const categoriasSugeridas = ref([]);
let debounceCategoria = null;

const onInputCategoria = () => {
  if (debounceCategoria) clearTimeout(debounceCategoria);

  // Limpiamos si está vacío o muy corto
  if (!form.categoria || form.categoria.length < 1) {
    categoriasSugeridas.value = [];
    return;
  }

  // Pequeño delay para no saturar la API
  debounceCategoria = setTimeout(async () => {
    try {
      const res = await apiClient.get(`/categorias?q=${encodeURIComponent(form.categoria)}`);
      categoriasSugeridas.value = res.data;
    } catch (e) {
      console.error("Error buscando categorías", e);
    }
  }, 250);
};

const seleccionarCategoria = (cat) => {
  form.categoria = cat;
  categoriasSugeridas.value = [];
};
// -------------------------------------

const notificacion = reactive({
  visible: false,
  titulo: '',
  mensaje: '',
  tipo: 'success'
});

const mostrarAlerta = (titulo, mensaje, tipo = 'success') => {
  notificacion.titulo = titulo;
  notificacion.mensaje = mensaje;
  notificacion.tipo = tipo;
  notificacion.visible = true;
  setTimeout(() => { notificacion.visible = false; }, 4000);
};

const busquedaInput = ref('');
const resultados = ref([]);
const buscando = ref(false);
const loading = ref(false);
const obteniendoUbicacion = ref(false);
let debounceTimeout = null;

let map = null;
let marker = null;

onMounted(async () => {

  if (!userStore.isAuthenticated) {
    modalLoginVisible.value = true;
    return;
  }

  initMap();
  detectarUbicacion();
});

const initMap = () => {
  map = L.map('mapContainer').setView([-34.6037, -58.3816], 5);
  L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    attribution: '© OpenStreetMap contributors'
  }).addTo(map);
  map.on('click', async (e) => {
    cerrarSugerencias();
    await procesarCoordenadas(e.latlng.lat, e.latlng.lng);
  });
};

const actualizarMarcador = (lat, lon, zoom = 15) => {
  if (marker) marker.setLatLng([lat, lon]);
  else marker = L.marker([lat, lon]).addTo(map);
  map.flyTo([lat, lon], zoom);
};

const detectarUbicacion = () => {
  if (!navigator.geolocation) {
    mostrarAlerta('GPS no disponible', 'Tu navegador no soporta geolocalización', 'error');
    return;
  }
  obteniendoUbicacion.value = true;
  navigator.geolocation.getCurrentPosition(
      async (pos) => {
        await procesarCoordenadas(pos.coords.latitude, pos.coords.longitude);
        obteniendoUbicacion.value = false;
        mostrarAlerta('Ubicación Detectada', 'Se ha centrado el mapa en tu posición.');
      },
      (err) => {
        console.warn(err);
        obteniendoUbicacion.value = false;
      },
      { enableHighAccuracy: true, timeout: 10000 }
  );
};

const procesarCoordenadas = async (lat, lon) => {
  form.lat = lat;
  form.lon = lon;
  actualizarMarcador(lat, lon);
  try {
    const url = `https://nominatim.openstreetmap.org/reverse?lat=${lat}&lon=${lon}&format=json&addressdetails=1`;
    const res = await axios.get(url);
    if (res.data && res.data.address) {
      const addr = res.data.address;
      form.pais = addr.country || '';
      form.provincia = addr.state || addr.region || '';
      form.localidad = addr.city || addr.town || addr.village || addr.municipality || '';
      busquedaInput.value = res.data.display_name;
    }
  } catch (e) { console.warn("Error reverse geo", e); }
};

const cerrarSugerencias = () => {
  resultados.value = [];
  categoriasSugeridas.value = []; // Cerrar también categorías al clickear fuera
};

const limpiarBusqueda = () => {
  busquedaInput.value = '';
  resultados.value = [];
};

const onInputBusqueda = () => {
  if (debounceTimeout) clearTimeout(debounceTimeout);
  if (!busquedaInput.value || busquedaInput.value.length < 3) {
    resultados.value = [];
    return;
  }
  debounceTimeout = setTimeout(async () => {
    if (!busquedaInput.value) {
      resultados.value = [];
      return;
    }
    buscando.value = true;
    try {
      const url = `https://nominatim.openstreetmap.org/search?q=${encodeURIComponent(busquedaInput.value)}&format=json&addressdetails=1&limit=5`;
      const res = await axios.get(url);
      if (!busquedaInput.value) {
        resultados.value = [];
        return;
      }
      resultados.value = res.data;
    } catch (error) {
      console.error(error);
    } finally {
      buscando.value = false;
    }
  }, 500);
};

const seleccionarUbicacion = (item) => {
  const lat = parseFloat(item.lat);
  const lon = parseFloat(item.lon);
  procesarCoordenadas(lat, lon);
  resultados.value = [];
};

const handleFileUpload = (event) => {
  form.archivos = Array.from(event.target.files);
};

const submitHecho = async () => {

  if (!userStore.isAuthenticated) {
    modalLoginVisible.value = true;
    return;
  }

  if (!form.lat || !form.lon || !form.fecha || !form.categoria) {
    mostrarAlerta('Faltan Datos', 'Por favor completa todos los campos y selecciona una ubicación.', 'error');
    return;
  }

  loading.value = true;
  try {
    const formData = new FormData();
    formData.append('titulo', form.titulo);
    formData.append('descripcion', form.resumen);
    formData.append('fechaHecho', form.fecha);
    formData.append('categoriaNombre', form.categoria);
    formData.append('latitud', form.lat);
    formData.append('longitud', form.lon);

    if (form.pais) formData.append('pais', form.pais);
    if (form.provincia) formData.append('provincia', form.provincia);
    if (form.localidad) formData.append('localidad', form.localidad);

    // Como ahora exigimos login, "esAnonimo" depende solo del checkbox
    formData.append('esAnonimo', form.anonimo);

    if (userStore.user && userStore.user.id) {
      formData.append('idUsuario', userStore.user.id);
    }

    form.archivos.forEach(file => {
      formData.append('archivos', file);
    });

    await apiClient.post('/hechos', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    });

    mostrarAlerta('¡Éxito!', 'Hecho publicado correctamente.');

    setTimeout(() => {
      router.push('/novedades');
    }, 1500);

  } catch (error) {
    console.error("Error:", error);
    mostrarAlerta('Error', error.response?.data?.message || 'Error al conectar con el servidor', 'error');
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.slide-fade-enter-active, .slide-fade-leave-active {
  transition: all 0.3s ease;
}
.slide-fade-enter-from, .slide-fade-leave-to {
  transform: translate(-50%, -20px);
  opacity: 0;
}
.animate-fade-in {
  animation: fadeIn 0.3s ease-out;
}
@keyframes fadeIn {
  from { opacity: 0; transform: scale(0.95); }
  to { opacity: 1; transform: scale(1); }
}
/* Agregamos una animación simple para las sugerencias */
.fade-enter-active, .fade-leave-active { transition: opacity 0.2s; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
</style>