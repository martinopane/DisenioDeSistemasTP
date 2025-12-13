<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-6xl mx-auto">

      <div class="flex justify-between items-end mb-6 border-b border-slate-700 pb-4">
        <div>
          <h1 class="text-3xl font-bold text-indigo-400">Revisión</h1>
          <p class="text-slate-400 text-sm">Validación de contenido pendiente.</p>
        </div>
        <div class="text-right">
          <span class="text-2xl font-bold text-white">{{ pendientes.length }}</span>
          <span class="text-xs text-slate-500 uppercase block">Pendientes</span>
        </div>
      </div>

      <div v-if="loading" class="py-20 text-center">
        <span class="animate-spin text-4xl block mb-2">⏳</span>
        <p class="text-slate-500">Cargando...</p>
      </div>

      <div v-else-if="pendientes.length === 0" class="py-20 text-center bg-slate-800 rounded-lg border border-slate-700 border-dashed">
        <p class="text-slate-400">No hay hechos pendientes de revisión.</p>
      </div>

      <div v-else class="space-y-4">
        <div v-for="hecho in pendientes" :key="hecho.id" class="bg-slate-800 p-5 rounded-lg border border-slate-700 shadow-sm flex flex-col md:flex-row gap-4 hover:border-indigo-500/30 transition-colors">

          <div class="flex-1">

            <div class="flex items-center gap-3 mb-2 text-xs">
              <span class="bg-indigo-900/50 text-indigo-300 px-2 py-0.5 rounded border border-indigo-500/30 font-bold uppercase tracking-wider">
                {{ obtenerNombreCategoria(hecho.categoria) }}
              </span>
              <span class="text-slate-500 font-mono flex items-center gap-1">
                📅 {{ hecho.fechaHecho }}
              </span>
            </div>

            <h3 class="text-xl font-bold text-white mb-2">{{ hecho.titulo }}</h3>
            <p class="text-slate-300 text-sm mb-4 leading-relaxed border-l-2 border-slate-600 pl-3 italic">
              "{{ hecho.descripcion }}"
            </p>

            <div class="flex flex-wrap gap-4 text-xs text-slate-400 bg-slate-900/30 p-3 rounded-lg border border-slate-700/50">

              <div class="flex items-center gap-2">
                <span class="text-lg">📍</span>
                <span class="font-medium text-slate-300">
                  {{ formatearUbicacion(hecho.ubicacion) }}
                </span>
              </div>

              <div class="w-px bg-slate-700 h-auto hidden md:block"></div>

              <div class="flex items-center gap-2">
                <span class="text-lg">👤</span>
                <span :class="hecho.anonimo ? 'italic opacity-70' : 'font-bold text-indigo-300'">
                  {{ formatearUsuario(hecho) }}
                </span>
              </div>
            </div>

          </div>

          <div class="flex md:flex-col gap-2 justify-center border-t md:border-t-0 md:border-l border-slate-700 pt-4 md:pt-0 md:pl-4 min-w-[140px]">
            <button @click="abrirModal(hecho, 'APROBAR')" class="bg-emerald-600 hover:bg-emerald-500 text-white py-2 px-3 rounded text-sm font-bold transition shadow-lg flex items-center justify-center gap-2">
              <span>✅</span> Aprobar
            </button>
            <button @click="abrirModal(hecho, 'SUGERIR')" class="bg-amber-600 hover:bg-amber-500 text-white py-2 px-3 rounded text-sm font-bold transition shadow-lg flex items-center justify-center gap-2">
              <span>📝</span> Sugerir
            </button>
            <button @click="abrirModal(hecho, 'RECHAZAR')" class="bg-red-600 hover:bg-red-500 text-white py-2 px-3 rounded text-sm font-bold transition shadow-lg flex items-center justify-center gap-2">
              <span>🚫</span> Rechazar
            </button>
          </div>
        </div>
      </div>

      <div v-if="modal.visible" class="fixed inset-0 z-50 flex items-center justify-center p-4 bg-black/90 backdrop-blur-sm">
        <div class="bg-slate-800 w-full max-w-md rounded-xl border border-slate-600 shadow-2xl overflow-hidden animate-in zoom-in-95 duration-200">

          <div :class="['px-6 py-4 border-b border-slate-700 flex justify-between items-center', headerColor]">
            <h3 class="font-bold text-white">{{ modalTitulo }}</h3>
            <button @click="cerrarModal" class="text-white/80 hover:text-white">✕</button>
          </div>

          <div class="p-6">
            <div v-if="modal.accion === 'APROBAR'">
              <label class="block text-xs font-bold text-slate-400 uppercase mb-2">Asignar Etiquetas</label>
              <div class="bg-slate-900 border border-slate-600 rounded p-2 flex flex-wrap gap-2 mb-2">
                <span v-for="(tag, i) in etiquetasSeleccionadas" :key="i" class="bg-indigo-600 text-white text-xs px-2 py-1 rounded-full flex items-center gap-1">
                  #{{ tag }} <button @click="removerEtiqueta(i)" class="hover:text-indigo-200 ml-1">×</button>
                </span>
                <input v-model="inputEtiqueta" @keydown.enter.prevent="agregarEtiqueta" @input="filtrarSugerencias" type="text" class="bg-transparent outline-none text-sm flex-1 min-w-[100px] text-white" placeholder="Escribe y Enter..." >
              </div>
              <ul v-if="sugerencias.length" class="bg-slate-700 rounded border border-slate-600 overflow-hidden">
                <li v-for="s in sugerencias" :key="s.id" @click="agregarTag(s.nombre)" class="px-3 py-2 text-xs text-slate-200 hover:bg-indigo-600 cursor-pointer border-b border-slate-600 last:border-0">{{ s.nombre }}</li>
              </ul>
            </div>

            <div v-else>
              <label class="block text-xs font-bold text-slate-400 uppercase mb-2">Motivo</label>
              <textarea v-model="comentario" rows="4" class="w-full bg-slate-900 border border-slate-600 rounded p-3 text-white text-sm focus:border-red-500 outline-none" placeholder="Explica la razón..."></textarea>
            </div>
          </div>

          <div class="px-6 py-4 bg-slate-900/50 border-t border-slate-700 flex justify-end gap-3">
            <button @click="cerrarModal" class="text-slate-400 hover:text-white text-sm">Cancelar</button>
            <button @click="confirmarAccion" :disabled="procesando" :class="['px-6 py-2 rounded text-sm font-bold text-white shadow-lg', btnColor]">
              {{ procesando ? '...' : 'Confirmar' }}
            </button>
          </div>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, computed } from 'vue';
import axiosAdmin from '../api/axiosAdmin';

const pendientes = ref([]);
const etiquetasDisponibles = ref([]);
const sugerencias = ref([]);
const loading = ref(true);
const procesando = ref(false);

const modal = reactive({ visible: false, hecho: null, accion: '' });
const comentario = ref('');
const inputEtiqueta = ref('');
const etiquetasSeleccionadas = ref([]);

// --- FUNCIONES DE FORMATO VISUAL ---

// Extrae solo el nombre si la categoría viene como objeto JSON
const obtenerNombreCategoria = (cat) => {
  if (!cat) return 'General';
  if (typeof cat === 'object' && cat.nombre) return cat.nombre;
  return cat; // Si es string directo
};

// Formatea la ubicación priorizando dirección sobre coordenadas
const formatearUbicacion = (ubi) => {
  if (!ubi) return 'Ubicación no disponible';

  // Intentamos armar la dirección
  const partes = [];
  if (ubi.pais) partes.push(ubi.pais);
  if (ubi.provincia) partes.push(ubi.provincia);
  if (ubi.localidad) partes.push(ubi.localidad);

  if (partes.length > 0) {
    return partes.join(' › '); // Usamos flecha bonita en vez de asterisco
  }

  // Fallback a coordenadas si no hay dirección textual
  if (ubi.latitud && ubi.longitud) {
    return `Lat: ${ubi.latitud.toFixed(4)}, Lon: ${ubi.longitud.toFixed(4)}`;
  }

  return 'Ubicación sin datos';
};

// Muestra nombre real o Anónimo
const formatearUsuario = (hecho) => {
  if (hecho.anonimo) return 'Anónimo';
  if (hecho.contribuyente) {
    return `${hecho.contribuyente.nombre} ${hecho.contribuyente.apellido}`;
  }
  return 'Usuario Desconocido'; // Caso borde (no anónimo pero sin datos)
};

// --- LOGICA DE NEGOCIO (Igual que antes) ---

onMounted(() => {
  cargarPendientes();
  cargarEtiquetas();
});

const cargarPendientes = async () => {
  try {
    const { data } = await axiosAdmin.get('/hechos/pendientes');
    pendientes.value = data;
  } catch (e) { console.error(e); }
  finally { loading.value = false; }
};

const cargarEtiquetas = async () => {
  try {
    const { data } = await axiosAdmin.get('/admin/etiquetas');
    etiquetasDisponibles.value = data || [];
  } catch (e) {}
};

const abrirModal = (hecho, accion) => {
  modal.hecho = hecho;
  modal.accion = accion;
  modal.visible = true;
  comentario.value = '';
  etiquetasSeleccionadas.value = [];
  inputEtiqueta.value = '';
  sugerencias.value = [];
};

const cerrarModal = () => { modal.visible = false; modal.hecho = null; };

const filtrarSugerencias = () => {
  const txt = inputEtiqueta.value.trim().toLowerCase();
  if (!txt) { sugerencias.value = []; return; }
  sugerencias.value = etiquetasDisponibles.value.filter(e =>
      e.nombre.toLowerCase().includes(txt) && !etiquetasSeleccionadas.value.includes(e.nombre.toUpperCase())
  ).slice(0,5);
};

const agregarEtiqueta = () => {
  const val = inputEtiqueta.value.trim().toUpperCase();
  if (val && !etiquetasSeleccionadas.value.includes(val)) etiquetasSeleccionadas.value.push(val);
  inputEtiqueta.value = ''; sugerencias.value = [];
};

const agregarTag = (nombre) => {
  const val = nombre.toUpperCase();
  if (!etiquetasSeleccionadas.value.includes(val)) etiquetasSeleccionadas.value.push(val);
  inputEtiqueta.value = ''; sugerencias.value = [];
};

const removerEtiqueta = (i) => etiquetasSeleccionadas.value.splice(i, 1);

const confirmarAccion = async () => {
  if (modal.accion !== 'APROBAR' && !comentario.value.trim()) { alert("Indica un motivo"); return; }
  procesando.value = true;
  try {
    await axiosAdmin.post(`/hechos/${modal.hecho.id}/revision`, {
      accion: modal.accion,
      comentario: comentario.value,
      etiquetas: modal.accion === 'APROBAR' ? etiquetasSeleccionadas.value : []
    });
    pendientes.value = pendientes.value.filter(h => h.id !== modal.hecho.id);
    if (modal.accion === 'APROBAR' && etiquetasSeleccionadas.value.length) cargarEtiquetas();
    cerrarModal();
  } catch (e) { alert("Error: " + (e.response?.data || e.message)); }
  finally { procesando.value = false; }
};

const modalTitulo = computed(() => {
  if (modal.accion === 'APROBAR') return 'Aprobar y Publicar';
  if (modal.accion === 'RECHAZAR') return 'Rechazar Contenido';
  return 'Sugerir Corrección';
});

const headerColor = computed(() => {
  if (modal.accion === 'APROBAR') return 'bg-emerald-600';
  if (modal.accion === 'RECHAZAR') return 'bg-red-600';
  return 'bg-amber-600';
});

const btnColor = computed(() => {
  if (modal.accion === 'APROBAR') return 'bg-emerald-600 hover:bg-emerald-500';
  if (modal.accion === 'RECHAZAR') return 'bg-red-600 hover:bg-red-500';
  return 'bg-amber-600 hover:bg-amber-500';
});
</script>