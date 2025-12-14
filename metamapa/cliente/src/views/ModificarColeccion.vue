<template>
  <div class="container mx-auto p-8">
    <div class="max-w-3xl mx-auto bg-white rounded-xl shadow-lg p-8 border border-gray-200">
      <h1 class="text-3xl font-extrabold text-black mb-6">Modificar Colección</h1>

      <div v-if="cargando" class="flex justify-center py-10">
        <div class="animate-spin rounded-full h-10 w-10 border-b-2 border-black"></div>
      </div>

      <form v-else @submit.prevent="guardarCambios" class="space-y-6">

        <div>
          <label class="block text-sm font-bold text-gray-900 mb-1">Título</label>
          <input
              v-model="form.titulo"
              type="text"
              placeholder="Dejar vacio para mantener actual"
              class="w-full rounded-md border-gray-400 text-black shadow-sm focus:border-black focus:ring-black placeholder-gray-400"
          />
        </div>

        <div>
          <label class="block text-sm font-bold text-gray-900 mb-1">Descripción</label>
          <textarea
              v-model="form.descripcion"
              rows="3"
              class="w-full rounded-md border-gray-400 text-black shadow-sm focus:border-black focus:ring-black"
          ></textarea>
        </div>

        <div>
          <label class="block text-sm font-bold text-gray-900 mb-1">Handle (URL única)</label>
          <input
              v-model="form.handle"
              type="text"
              class="w-full bg-gray-100 rounded-md border-gray-400 text-black shadow-sm focus:border-black focus:ring-black"
          />
        </div>

        <div>
          <label class="block text-sm font-bold text-gray-900 mb-1">Tipo de Consenso</label>
          <select
              v-model="form.consenso"
              class="w-full rounded-md border-gray-400 text-black shadow-sm focus:border-black focus:ring-black"
          >
            <option value="ConsensoAbsoluto">Absoluto</option>
            <option value="ConsensoMayoriaSimple">Mayoría Simple</option>
            <option value="ConsensoMultiplesMenciones">Múltiples Menciones</option>
          </select>
        </div>

        <div class="border-t border-gray-300 pt-6">
          <div class="flex justify-between items-center mb-4">
            <h3 class="text-lg font-bold text-black">Criterios de Pertenencia</h3>
            <button
                type="button"
                @click="agregarCriterio"
                class="text-sm text-blue-800 hover:text-blue-900 font-bold border border-blue-200 bg-blue-50 px-3 py-1 rounded"
            >
              + Agregar Criterio
            </button>
          </div>

          <div v-if="form.criterios.length === 0" class="text-gray-600 text-sm font-medium italic mb-4">
            No hay criterios definidos.
          </div>

          <div v-for="(criterio, index) in form.criterios" :key="index" class="bg-gray-50 p-4 rounded-lg mb-4 border border-gray-300 relative">
            <button
                type="button"
                @click="eliminarCriterio(index)"
                class="absolute top-2 right-2 text-red-600 hover:text-red-900 font-bold text-lg"
            >
              &times;
            </button>

            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label class="block text-xs font-black text-gray-800 uppercase mb-1">Tipo</label>
                <select
                    v-model="criterio.tipo"
                    class="w-full text-sm rounded-md border-gray-400 text-black font-medium"
                >
                  <option value="categoria">Categoría</option>
                  <option value="fechaHecho">Fecha del Hecho</option>
                  <option value="fechaCarga">Fecha de Carga</option>
                  <option value="Origen">Origen</option>
                </select>
              </div>

              <div v-if="criterio.tipo === 'categoria'">
                <label class="block text-xs font-black text-gray-800 uppercase mb-1">Nombre Categoría</label>
                <input v-model="criterio.categoria" type="text" class="w-full text-sm rounded-md border-gray-400 text-black font-medium">
              </div>

              <div v-if="criterio.tipo === 'Origen'">
                <label class="block text-xs font-black text-gray-800 uppercase mb-1">Nombre Origen</label>
                <input v-model="criterio.origen" type="text" class="w-full text-sm rounded-md border-gray-400 text-black font-medium">
              </div>

              <template v-if="criterio.tipo === 'fechaHecho' || criterio.tipo === 'fechaCarga'">
                <div>
                  <label class="block text-xs font-black text-gray-800 uppercase mb-1">Desde</label>
                  <input v-model="criterio.fechaDesde" type="date" class="w-full text-sm rounded-md border-gray-400 text-black font-medium">
                </div>
                <div>
                  <label class="block text-xs font-black text-gray-800 uppercase mb-1">Hasta</label>
                  <input v-model="criterio.fechaHasta" type="date" class="w-full text-sm rounded-md border-gray-400 text-black font-medium">
                </div>
              </template>
            </div>
          </div>
        </div>

        <div class="flex justify-end gap-4 mt-8">
          <button
              type="button"
              @click="$router.push('/colecciones')"
              class="px-4 py-2 bg-gray-200 text-gray-900 rounded-md hover:bg-gray-300 font-bold border border-gray-300"
          >
            Cancelar
          </button>
          <button
              type="submit"
              class="px-6 py-2 bg-black text-white rounded-md hover:bg-gray-800 font-bold shadow-lg transition-transform transform active:scale-95"
          >
            Guardar Cambios
          </button>
        </div>

      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import axiosClient from '../api/axiosClient';
import axiosAdmin from '../api/axiosAdmin';

const route = useRoute();
const router = useRouter();
const handleOriginal = route.params.handle;
const cargando = ref(true);

// Estado del formulario
const form = ref({
  titulo: '',
  descripcion: '',
  handle: '',
  consenso: '',
  criterios: []
});

// Guardamos el estado original para comparar cambios
let originalData = {};

onMounted(async () => {
  try {
    // 1. Buscamos la colección actual
    const response = await axiosClient.get(`/colecciones`);
    const coleccionEncontrada = response.data.find(c => c.handle === handleOriginal);

    if (coleccionEncontrada) {
      // 2. Cargamos los datos en el formulario
      form.value.titulo = coleccionEncontrada.titulo;
      form.value.descripcion = coleccionEncontrada.descripcion;
      form.value.handle = coleccionEncontrada.handle;

      // Intentamos recuperar consenso y criterios si el backend los devuelve, sino defaults
      form.value.consenso = coleccionEncontrada.consenso || 'ConsensoAbsoluto';
      form.value.criterios = coleccionEncontrada.criterios || [];

      // 3. Guardamos copia profunda para comparar después
      originalData = JSON.parse(JSON.stringify(form.value));
    } else {
      alert("Colección no encontrada");
      router.push('/colecciones');
    }
  } catch (error) {
    console.error("Error cargando colección:", error);
  } finally {
    cargando.value = false;
  }
});

const agregarCriterio = () => {
  form.value.criterios.push({ tipo: 'categoria', categoria: '' });
};

const eliminarCriterio = (index) => {
  form.value.criterios.splice(index, 1);
};

const guardarCambios = async () => {
  try {
    // 4. Lógica de "Solo lo modificado" (Partial Update)
    const payload = {};

    // Comparamos campo por campo
    if (form.value.titulo !== originalData.titulo) payload.titulo = form.value.titulo;
    if (form.value.descripcion !== originalData.descripcion) payload.descripcion = form.value.descripcion;
    if (form.value.handle !== originalData.handle) payload.handle = form.value.handle;
    if (form.value.consenso !== originalData.consenso) payload.consenso = form.value.consenso;

    // Para criterios (array complejo), si cambió algo enviamos todo el array nuevo
    if (JSON.stringify(form.value.criterios) !== JSON.stringify(originalData.criterios)) {
      payload.criterios = form.value.criterios;
    }

    // 5. Verificamos si hay algo que enviar
    if (Object.keys(payload).length === 0) {
      alert("No has realizado ninguna modificación.");
      return;
    }

    // 6. Enviamos solo el payload con los cambios
    await axiosAdmin.patch(`/admin/colecciones/${handleOriginal}`, payload);

    alert('Colección modificada con éxito');
    router.push('/colecciones');

  } catch (error) {
    console.error("Error al guardar:", error);
    alert("Error al guardar los cambios: " + (error.response?.data || error.message));
  }
};
</script>