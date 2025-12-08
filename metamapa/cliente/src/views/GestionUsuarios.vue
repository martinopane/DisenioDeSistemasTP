<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-7xl mx-auto">

      <div class="flex justify-between items-center mb-8 border-b border-slate-700 pb-4">
        <div>
          <h1 class="text-3xl font-bold text-indigo-400">Gestión de Usuarios</h1>
          <p class="text-slate-400 text-sm">Administra los roles de los usuarios registrados.</p>
        </div>
        <div class="bg-slate-800 px-4 py-2 rounded-lg border border-slate-700">
          <span class="text-2xl font-bold text-indigo-400">{{ usuarios.length }}</span>
          <span class="text-xs text-slate-400 ml-2 uppercase tracking-wider">Registrados</span>
        </div>
      </div>

      <div class="mb-6">
        <input v-model="busqueda" type="text"
               class="w-full bg-slate-800 border border-slate-700 rounded-lg p-3 text-white placeholder-slate-500 focus:ring-2 focus:ring-indigo-500 outline-none transition-all"
               placeholder="Buscar por usuario, email o nombre real..." />
      </div>

      <div class="bg-slate-800 rounded-xl border border-slate-700 overflow-hidden shadow-xl">
        <div class="overflow-x-auto">
          <table class="w-full text-left border-collapse">
            <thead>
            <tr class="bg-slate-900/50 text-slate-400 text-xs uppercase tracking-wider border-b border-slate-700">
              <th class="p-4 font-medium">Usuario / Email</th>
              <th class="p-4 font-medium">Nombre Real</th>
              <th class="p-4 font-medium text-center">Rol (Admin)</th>
            </tr>
            </thead>
            <tbody class="divide-y divide-slate-700 text-sm">
            <tr v-if="loading" class="text-center"><td colspan="3" class="p-8 text-slate-500">Cargando usuarios...</td></tr>

            <tr v-else-if="usuariosFiltrados.length === 0" class="text-center"><td colspan="3" class="p-8 text-slate-500">No se encontraron usuarios.</td></tr>

            <tr v-else v-for="user in usuariosFiltrados" :key="user.id" class="hover:bg-slate-700/30 transition-colors group">

              <td class="p-4">
                <div class="font-bold text-white">{{ user.usuario }}</div>
                <div class="text-xs text-slate-500">{{ user.email }}</div>
              </td>

              <td class="p-4 text-slate-300">
                {{ user.nombreCompleto }}
              </td>

              <td class="p-4 text-center">
                <button @click="toggleAdmin(user)"
                        :class="['px-4 py-1.5 rounded-full text-xs font-bold border transition-all shadow-sm',
                                   user.esAdmin
                                   ? 'bg-indigo-500 text-white border-indigo-400 hover:bg-indigo-600'
                                   : 'bg-slate-700 text-slate-400 border-slate-600 hover:bg-slate-600 hover:text-white']">
                  {{ user.esAdmin ? 'ADMINISTRADOR' : 'USUARIO' }}
                </button>
              </td>

            </tr>
            </tbody>
          </table>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import axiosAdmin from '../api/axiosAdmin';

const usuarios = ref([]);
const busqueda = ref('');
const loading = ref(true);

const cargarUsuarios = async () => {
  loading.value = true;
  try {
    const { data } = await axiosAdmin.get('/admin/usuarios');
    usuarios.value = data;
  } catch (error) {
    console.error("Error cargando usuarios:", error);
  } finally {
    loading.value = false;
  }
};

const toggleAdmin = async (user) => {
  // Confirmación simple
  const nuevoEstado = !user.esAdmin;
  const accion = nuevoEstado ? "dar permisos de Administrador a" : "quitar permisos de Administrador a";

  if(!confirm(`¿Estás seguro de ${accion} ${user.usuario}?`)) return;

  // Optimistic UI update (actualizamos visualmente antes de que termine el request)
  user.esAdmin = nuevoEstado;

  try {
    await axiosAdmin.patch(`/admin/usuarios/${user.id}/rol-admin`, { esAdmin: nuevoEstado });
  } catch (error) {
    // Si falla, revertimos el cambio visual
    user.esAdmin = !nuevoEstado;
    alert("Error al cambiar el rol: " + (error.response?.data || error.message));
  }
};

const usuariosFiltrados = computed(() => {
  const q = busqueda.value.toLowerCase();
  return usuarios.value.filter(u =>
      u.usuario.toLowerCase().includes(q) ||
      (u.email && u.email.toLowerCase().includes(q)) ||
      (u.nombreCompleto && u.nombreCompleto.toLowerCase().includes(q))
  );
});

onMounted(() => {
  cargarUsuarios();
});
</script>