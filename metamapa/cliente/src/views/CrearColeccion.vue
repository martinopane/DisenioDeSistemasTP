<template>
  <div class="container mx-auto p-8">
    <h1 class="text-3xl font-bold mb-6 text-gray-800">Crear Nueva Colección</h1>

    <div class="bg-white p-8 rounded-lg shadow-lg">
      <form @submit.prevent="guardarColeccion">

        <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
          <div>
            <label class="block text-gray-700 text-sm font-bold mb-2" for="titulo">Título</label>
            <input
                v-model="form.titulo"
                id="titulo"
                type="text"
                class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:ring-2 focus:ring-blue-500"
                placeholder="Ej: Desastres 2024"
                required
            >
          </div>

          <div>
            <label class="block text-gray-700 text-sm font-bold mb-2" for="handle">Handle (ID único)</label>
            <input
                v-model="form.handle"
                id="handle"
                type="text"
                class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:ring-2 focus:ring-blue-500"
                placeholder="Ej: desastres2024"
                required
            >
            <p class="text-xs text-gray-500 mt-1">Solo letras y números, sin espacios.</p>
          </div>
        </div>

        <div class="mb-6">
          <label class="block text-gray-700 text-sm font-bold mb-2" for="descripcion">Descripción</label>
          <textarea
              v-model="form.descripcion"
              id="descripcion"
              class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:ring-2 focus:ring-blue-500"
              placeholder="Descripción breve de la colección"
              rows="3"
              required
          ></textarea>
        </div>

        <div class="mb-6">
          <label class="block text-gray-700 text-sm font-bold mb-2" for="consenso">Tipo de Consenso</label>
          <select
              v-model="form.consenso"
              id="consenso"
              class="shadow border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:ring-2 focus:ring-blue-500"
              required
          >
            <option value="ConsensoAbsoluto">Consenso Absoluto</option>
            <option value="ConsensoMayoriaSimple">Mayoría Simple</option>
            <option value="ConsensoTrue">Sin restricciones (True)</option>
            <option value="ConsensoMultiplesMenciones">Múltiples Menciones</option>
          </select>
        </div>

        <hr class="my-6 border-t border-gray-300">

        <h3 class="text-xl font-bold mb-4 text-gray-800">Criterios de Pertenencia</h3>

        <div class="bg-gray-50 p-4 rounded mb-4 border border-gray-200">
          <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4 items-end">

            <div>
              <label class="block text-gray-700 text-sm font-bold mb-2">Tipo de Criterio</label>
              <select
                  v-model="nuevoCriterio.tipo"
                  class="shadow border rounded w-full py-2 px-3 text-gray-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
              >
                <option value="" disabled>Seleccionar...</option>
                <option value="categoria">Categoría</option>
                <option value="fechahecho">Fecha del Hecho</option>
                <option value="fechaCarga">Fecha de Carga</option>
                <option value="Origen">Origen de Datos</option>
              </select>
            </div>

            <div class="col-span-2">
              <div v-if="nuevoCriterio.tipo === 'categoria'">
                <input
                    v-model="nuevoCriterio.categoria"
                    type="text"
                    placeholder="Nombre Categoría"
                    class="shadow border rounded w-full py-2 px-3 text-gray-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
              </div>

              <div v-if="['fechahecho', 'fechaCarga'].includes(nuevoCriterio.tipo)" class="flex gap-2">
                <div class="w-1/2">
                  <label class="text-xs text-gray-600 block mb-1">Desde</label>
                  <input
                      v-model="nuevoCriterio.fechaDesde"
                      type="date"
                      class="shadow border rounded w-full py-2 px-3 text-gray-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
                  >
                </div>
                <div class="w-1/2">
                  <label class="text-xs text-gray-600 block mb-1">Hasta</label>
                  <input
                      v-model="nuevoCriterio.fechaHasta"
                      type="date"
                      class="shadow border rounded w-full py-2 px-3 text-gray-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
                  >
                </div>
              </div>

              <div v-if="nuevoCriterio.tipo === 'Origen'">
                <input
                    v-model="nuevoCriterio.origen"
                    type="text"
                    placeholder="Nombre Origen"
                    class="shadow border rounded w-full py-2 px-3 text-gray-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
              </div>
            </div>
          </div>

          <button
              type="button"
              @click="agregarCriterio"
              class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none shadow transition duration-150 ease-in-out"
              :disabled="!esCriterioValido"
              :class="{'opacity-50 cursor-not-allowed': !esCriterioValido}"
          >
            Agregar Criterio
          </button>
        </div>

        <div class="mb-6">
          <label class="block text-gray-700 text-sm font-bold mb-2">Criterios Seleccionados:</label>
          <ul class="space-y-2">
            <li v-if="criterios.length === 0" class="italic text-gray-400 bg-gray-50 p-2 rounded border border-dashed text-center">
              No has agregado ningún criterio.
            </li>
            <li
                v-for="(criterio, index) in criterios"
                :key="index"
                class="flex justify-between items-center bg-white p-3 rounded shadow-sm border border-gray-200"
            >
              <span class="text-gray-700 font-medium">{{ textoCriterio(criterio) }}</span>
              <button
                  type="button"
                  @click="eliminarCriterio(index)"
                  class="text-red-500 hover:text-red-700 font-bold ml-4 px-2 hover:bg-red-50 rounded"
              >
                ✕
              </button>
            </li>
          </ul>
        </div>

        <div class="flex items-center justify-end gap-4 mt-8 pt-4 border-t border-gray-100">
          <router-link
              to="/admin/colecciones"
              class="text-gray-600 hover:text-gray-800 font-bold py-2 px-4"
          >
            Cancelar
          </router-link>
          <button
              type="submit"
              class="bg-green-600 hover:bg-green-800 text-white font-bold py-2 px-6 rounded shadow focus:outline-none transform active:scale-95 transition-transform"
              :disabled="enviando"
              :class="{'opacity-75 cursor-wait': enviando}"
          >
            {{ enviando ? 'Creando...' : 'Crear Colección' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue';
import { useRouter } from 'vue-router';
// Asegúrate de que este archivo exista y esté configurado con la baseURL correcta
import axiosAdmin from '../api/axiosAdmin';

const router = useRouter();
const enviando = ref(false);

// Formulario principal alineado con Coleccion.java y el Controller
const form = reactive({
  titulo: '',
  handle: '',
  descripcion: '',
  consenso: 'ConsensoAbsoluto', // Valor por defecto válido
});

const criterios = ref([]);

// Estado temporal para la creación de criterios
const nuevoCriterio = reactive({
  tipo: '',
  categoria: '',
  fechaDesde: '',
  fechaHasta: '',
  origen: ''
});

// Validación para habilitar el botón "Agregar Criterio"
const esCriterioValido = computed(() => {
  if (!nuevoCriterio.tipo) return false;

  switch (nuevoCriterio.tipo) {
    case 'categoria':
      return !!nuevoCriterio.categoria;
    case 'fechahecho':
    case 'fechaCarga':
      return nuevoCriterio.fechaDesde && nuevoCriterio.fechaHasta;
    case 'Origen':
      return !!nuevoCriterio.origen;
    default:
      return false;
  }
});

const agregarCriterio = () => {
  // Construimos el objeto tal cual lo espera el parser del backend (parsearCriterios)
  const criterioAEnviar = { tipo: nuevoCriterio.tipo };

  if (nuevoCriterio.tipo === 'categoria') {
    criterioAEnviar.categoria = nuevoCriterio.categoria;
  } else if (['fechahecho', 'fechaCarga'].includes(nuevoCriterio.tipo)) {
    criterioAEnviar.fechaDesde = nuevoCriterio.fechaDesde;
    criterioAEnviar.fechaHasta = nuevoCriterio.fechaHasta;
  } else if (nuevoCriterio.tipo === 'Origen') {
    criterioAEnviar.origen = nuevoCriterio.origen;
  }

  criterios.value.push(criterioAEnviar);

  // Limpiamos los inputs del criterio
  nuevoCriterio.categoria = '';
  nuevoCriterio.fechaDesde = '';
  nuevoCriterio.fechaHasta = '';
  nuevoCriterio.origen = '';
  // Mantenemos el tipo seleccionado por comodidad del usuario
};

const eliminarCriterio = (index) => {
  criterios.value.splice(index, 1);
};

// Formatea el criterio para mostrarlo legible en la lista
const textoCriterio = (c) => {
  const mapaNombres = {
    categoria: 'Categoría',
    fechahecho: 'Fecha Hecho',
    fechaCarga: 'Fecha Carga',
    Origen: 'Origen de Datos'
  };

  let detalle = '';
  if (c.tipo === 'categoria') detalle = c.categoria;
  else if (c.tipo.includes('fecha')) detalle = `${c.fechaDesde} al ${c.fechaHasta}`;
  else if (c.tipo === 'Origen') detalle = c.origen;

  return `${mapaNombres[c.tipo] || c.tipo}: ${detalle}`;
};

const guardarColeccion = async () => {
  // Regex debe coincidir con HANDLE_PATTERN del backend: "^[a-zA-Z0-9]+$"
  const handlePattern = /^[a-zA-Z0-9]+$/;
  if (!handlePattern.test(form.handle)) {
    alert("El handle solo puede contener letras y números, sin espacios.");
    return;
  }

  enviando.value = true;
  try {
    const payload = {
      ...form,
      criterios: criterios.value
    };

    // Endpoint POST definido en ColeccionController.java
    await apiAdmin.post('/admin/colecciones', payload);

    alert("Colección creada con éxito");
    router.push('/admin/colecciones');

  } catch (error) {
    console.error('Error creando colección:', error);
    // Manejo de errores 409 (Conflict) o 400 (Bad Request) que retorna la API
    const mensaje = error.response?.data || 'Error al conectar con el servidor.';
    alert(`Error: ${typeof mensaje === 'object' ? JSON.stringify(mensaje) : mensaje}`);
  } finally {
    enviando.value = false;
  }
};
</script>