<template>
  <div class="min-h-screen bg-gray-100 p-6">
    <div class="max-w-3xl mx-auto bg-white rounded-lg shadow-md p-8">
      <h1 class="text-2xl font-bold text-gray-800 mb-6">Nueva Colección</h1>

      <form @submit.prevent="crearColeccion">

        <div class="mb-4">
          <label class="block text-gray-700 font-bold mb-2">Título</label>
          <input v-model="form.titulo" type="text" required class="w-full border border-gray-300 rounded px-3 py-2 focus:ring-2 focus:ring-blue-500 outline-none" placeholder="Ej: Incendios Córdoba 2025">
        </div>

        <div class="mb-4">
          <label class="block text-gray-700 font-bold mb-2">Descripción</label>
          <textarea v-model="form.descripcion" rows="3" class="w-full border border-gray-300 rounded px-3 py-2 focus:ring-2 focus:ring-blue-500 outline-none"></textarea>
        </div>

        <div class="mb-4">
          <label class="block text-gray-700 font-bold mb-2">Handle (URL)</label>
          <input v-model="form.handle" type="text" required pattern="[a-zA-Z0-9]+" title="Solo letras y números" class="w-full border border-gray-300 rounded px-3 py-2 bg-gray-50" placeholder="Ej: incendios2025">
          <p class="text-xs text-gray-500 mt-1">Identificador único para la URL (sin espacios).</p>
        </div>

        <div class="mb-6">
          <label class="block text-gray-700 font-bold mb-2">Algoritmo de Consenso</label>
          <select v-model="form.consenso" class="w-full border border-gray-300 rounded px-3 py-2 bg-white">
            <option value="ConsensoMayoriaSimple">Mayoría Simple</option>
            <option value="ConsensoAbsoluto">Absoluto (Unanimidad)</option>
            <option value="ConsensoMultiplesMenciones">Múltiples Menciones</option>
          </select>
        </div>

        <div class="mb-6 p-4 bg-blue-50 rounded border border-blue-100">
          <h3 class="font-bold text-blue-800 mb-2">Fuentes de Datos</h3>
          <label class="flex items-center space-x-2 mb-2 cursor-pointer">
            <input type="checkbox" value="DATASET" v-model="fuentes" class="form-checkbox h-5 w-5 text-blue-600">
            <span class="text-gray-700">Datos Oficiales (Datasets)</span>
          </label>
          <label class="flex items-center space-x-2 cursor-pointer">
            <input type="checkbox" value="CONTRIBUYENTE" v-model="fuentes" class="form-checkbox h-5 w-5 text-blue-600">
            <span class="text-gray-700">Reportes de Usuarios (Crowdsourcing)</span>
          </label>
        </div>

        <div class="flex justify-end gap-4">
          <button type="button" @click="$router.back()" class="text-gray-600 font-semibold hover:underline">Cancelar</button>
          <button type="submit" :disabled="loading" class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-6 rounded transition disabled:opacity-50">
            {{ loading ? 'Creando...' : 'Crear Colección' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axios from 'axios';
// CAMBIO: Importamos el store en lugar de authService
import { userStore } from '../stores/userStore';

const router = useRouter();
const loading = ref(false);
const fuentes = ref(['DATASET', 'CONTRIBUYENTE']);

const form = ref({
  titulo: '',
  descripcion: '',
  handle: '',
  consenso: 'ConsensoMayoriaSimple'
});

// Validación de seguridad al montar
onMounted(() => {
  if (!userStore.isAuthenticated || !userStore.isAdmin) {
    alert("Acceso denegado: Se requieren permisos de administrador.");
    router.push('/');
  }
});

const crearColeccion = async () => {
  loading.value = true;

  const criterios = fuentes.value.map(origen => ({
    tipo: 'Origen',
    origen: origen
  }));

  const payload = {
    ...form.value,
    criterios: criterios
  };

  try {
    // 1. Obtener el token del store (Local o Keycloak)
    const token = userStore.token;

    if (!token) {
      alert("Error: No se encontró el token de sesión.");
      loading.value = false;
      return;
    }

    // 2. Enviar petición al puerto ADMIN (8081) CON el token
    await axios.post('http://localhost:8081/admin/colecciones', payload, {
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });

    alert('¡Colección creada con éxito!');
    router.push('/colecciones');

  } catch (error) {
    console.error("Error creando colección:", error);
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      alert("No tienes permisos para realizar esta acción o tu sesión expiró.");
    } else {
      alert('Error al crear la colección. Revisa que el handle no esté repetido.');
    }
  } finally {
    loading.value = false;
  }
};
</script>