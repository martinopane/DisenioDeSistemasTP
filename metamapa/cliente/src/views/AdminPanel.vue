<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-6xl mx-auto">

      <div class="mb-8 border-b border-slate-700 pb-4">
        <h1 class="text-3xl font-bold text-indigo-400">Panel de Administración</h1>
        <p class="text-slate-400 text-sm mt-1">Herramientas de gestión y control de MetaMapa.</p>
      </div>

      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">

        <div @click="$router.push('/admin/gestion-usuarios')" class="admin-card group">
          <div class="card-icon bg-indigo-900/30 group-hover:bg-indigo-600 text-indigo-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24"
              stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z" />
            </svg>
          </div>
          <h2 class="card-title group-hover:text-indigo-400">Usuarios y Roles</h2>
          <p class="card-desc">Administrar cuentas y permisos.</p>
        </div>

        <div @click="$router.push('/admin/crear-coleccion')" class="admin-card group hover:border-green-500">
          <div class="card-icon bg-green-900/30 group-hover:bg-green-600 text-green-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24"
              stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
            </svg>
          </div>
          <h2 class="card-title group-hover:text-green-400">Nueva Colección</h2>
          <p class="card-desc">Crear colecciones de datos.</p>
        </div>

        <div @click="$router.push('/admin/revision-hechos')" class="admin-card group hover:border-orange-500">
          <div class="card-icon bg-orange-900/30 group-hover:bg-orange-600 text-orange-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24"
              stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <h2 class="card-title group-hover:text-orange-400">Revisión de Hechos</h2>
          <p class="card-desc">Aprobar o rechazar reportes.</p>
        </div>

        <div @click="$router.push('/solicitudes')" class="admin-card group hover:border-red-500">
          <div class="card-icon bg-red-900/30 group-hover:bg-red-600 text-red-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24"
              stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
            </svg>
          </div>
          <h2 class="card-title group-hover:text-red-400">Solicitudes de Baja</h2>
          <p class="card-desc">Gestionar pedidos de eliminación.</p>
        </div>

        <div @click="$router.push('/estadisticas')" class="admin-card group hover:border-blue-500">
          <div class="card-icon bg-blue-900/30 group-hover:bg-blue-600 text-blue-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24"
              stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
            </svg>
          </div>
          <h2 class="card-title group-hover:text-blue-400">Estadísticas</h2>
          <p class="card-desc">Ver métricas del sistema.</p>
        </div>

        <div @click="$router.push('/admin/administrar-fuentes')" class="admin-card group hover:border-blue-500">
          <div class="card-icon bg-blue-900/30 group-hover:bg-blue-600 text-blue-400 group-hover:text-white">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8" fill="none" viewBox="0 0 24 24"
              stroke="currentColor">
              <!-- Carpeta -->
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M3 7a2 2 0 012-2h4l2 2h6a2 2 0 012 2v8a2 2 0 01-2 2H5a2 2 0 01-2-2V7z" />
              <!-- Signo + central -->
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 10v4m-2-2h4" />
            </svg>

          </div>
          <h2 class="card-title group-hover:text-blue-400">Administrar Fuentes</h2>
          <p class="card-desc">Agregar o quitar fuentes estáticas y proxy</p>
        </div>

      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { userStore } from '../stores/userStore';

const router = useRouter();

onMounted(() => {
  if (!userStore.isAuthenticated || !userStore.isAdmin) {
    router.push('/');
  }
});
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