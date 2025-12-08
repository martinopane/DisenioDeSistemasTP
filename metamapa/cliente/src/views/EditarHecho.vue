<template>
  <div class="min-h-screen bg-slate-900 text-white p-6 relative">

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

    <div class="max-w-4xl mx-auto">
      <h1 class="text-3xl font-bold mb-6 text-indigo-400">Editar Hecho</h1>

      <div v-if="loading" class="text-center py-10">
        <div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-indigo-500 mx-auto"></div>
        <p class="mt-4 text-slate-400">Cargando datos...</p>
      </div>

      <form v-else @submit.prevent="guardarCambios" class="bg-slate-800 p-6 rounded-lg shadow-lg border border-slate-700">

        <div class="mb-6">
          <label class="block text-sm font-medium text-slate-400 mb-1">Título</label>
          <input v-model="form.titulo" type="text" required
                 class="w-full bg-slate-900 border border-slate-600 rounded p-2 focus:border-indigo-500 outline-none text-white transition-colors placeholder-slate-600"
                 placeholder="Título del hecho" />
        </div>

        <div class="mb-6">
          <label class="block text-sm font-medium text-slate-400 mb-1">Descripción</label>
          <textarea v-model="form.descripcion" rows="5" required
                    class="w-full bg-slate-900 border border-slate-600 rounded p-2 focus:border-indigo-500 outline-none text-white transition-colors placeholder-slate-600"
                    placeholder="Describe los detalles actualizados..."></textarea>
        </div>

        <div class="flex items-center gap-4">
          <button type="submit" :disabled="guardando"
                  class="bg-indigo-600 hover:bg-indigo-700 disabled:bg-slate-600 text-white font-bold py-2 px-6 rounded-lg transition-all flex items-center gap-2 shadow-lg shadow-indigo-500/20">
            <span v-if="guardando" class="animate-spin">⌛</span>
            {{ guardando ? 'Guardando...' : 'Guardar Cambios' }}
          </button>

          <router-link to="/mis-hechos" class="text-slate-400 hover:text-white underline transition-colors">
            Cancelar
          </router-link>
        </div>

      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import axiosClient from '../api/axiosClient';
import { userStore } from '../stores/userStore';

const route = useRoute();
const router = useRouter();
const loading = ref(true);
const guardando = ref(false);

const form = reactive({
  titulo: '',
  descripcion: ''
});

// Estado de la notificación
const notificacion = reactive({
  visible: false,
  titulo: '',
  mensaje: '',
  tipo: 'success'
});

const mostrarNotificacion = (titulo, mensaje, tipo = 'success') => {
  notificacion.titulo = titulo;
  notificacion.mensaje = mensaje;
  notificacion.tipo = tipo;
  notificacion.visible = true;

  // Ocultar automáticamente después de 4 segundos (si no es redirección inmediata)
  if(tipo === 'error') {
    setTimeout(() => { notificacion.visible = false; }, 4000);
  }
};

const cargarHecho = async () => {
  try {
    const id = route.params.id;
    // Usamos la ruta genérica para leer (puede ser pública o privada según tu config)
    // Recomendado: /api/hechos/{id} si ya protegiste todo
    const { data } = await axiosClient.get(`/hechos/${id}`);

    form.titulo = data.titulo;
    form.descripcion = data.descripcion;
  } catch (error) {
    console.error("Error al cargar el hecho:", error);
    mostrarNotificacion('Error', 'No se pudo cargar el hecho o no existe.', 'error');
    setTimeout(() => router.push('/mis-hechos'), 2000);
  } finally {
    loading.value = false;
  }
};

const guardarCambios = async () => {
  guardando.value = true;
  try {
    const id = route.params.id;

    await axiosClient.put(`/api/hechos/${id}`, {
      titulo: form.titulo,
      descripcion: form.descripcion,
      idUsuario: userStore.user?.id
    });

    // ÉXITO: Mostrar notificación bonita
    mostrarNotificacion('¡Actualizado!', 'Los cambios se han guardado correctamente.', 'success');

    // Esperar 1.5 segundos para que el usuario lea el mensaje antes de volver
    setTimeout(() => {
      router.push('/mis-hechos');
    }, 1500);

  } catch (error) {
    console.error("Error al guardar:", error);
    const mensajeError = error.response?.data || error.message;
    mostrarNotificacion('Error al guardar', mensajeError, 'error');
  } finally {
    guardando.value = false;
  }
};

onMounted(() => {
  if (!userStore.isAuthenticated) {
    router.push('/');
    return;
  }
  cargarHecho();
});
</script>

<style scoped>
/* Animación para la notificación */
.slide-fade-enter-active, .slide-fade-leave-active {
  transition: all 0.3s ease;
}
.slide-fade-enter-from, .slide-fade-leave-to {
  transform: translate(-50%, -20px); /* Mueve hacia arriba y mantiene centrado horizontal */
  opacity: 0;
}
</style>