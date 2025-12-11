<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-7xl mx-auto">

      <div class="flex flex-col md:flex-row justify-between items-center mb-8 border-b border-slate-700 pb-4 gap-4">
        <div>
          <h1 class="text-3xl font-bold text-indigo-400">Gestión de Usuarios</h1>
          <p class="text-slate-400 text-sm">Administra y crea usuarios locales.</p>
        </div>

        <div class="flex gap-4">
          <div class="bg-slate-800 px-4 py-2 rounded-lg border border-slate-700 flex flex-col items-center">
            <span class="text-2xl font-bold text-indigo-400 leading-none">{{ usuarios.length }}</span>
            <span class="text-[10px] text-slate-400 uppercase tracking-wider">Total</span>
          </div>

          <button @click="mostrarModal = true" class="bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-2 px-4 rounded-lg shadow-lg flex items-center gap-2 transition-transform hover:scale-105">
            <span>+</span> Nuevo Usuario
          </button>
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
              <td class="p-4 text-slate-300">{{ user.nombreCompleto }}</td>
              <td class="p-4 text-center">
                <button @click="toggleAdmin(user)"
                        :class="['px-4 py-1.5 rounded-full text-xs font-bold border transition-all shadow-sm',
                                   user.esAdmin ? 'bg-indigo-500 text-white border-indigo-400 hover:bg-indigo-600' : 'bg-slate-700 text-slate-400 border-slate-600 hover:bg-slate-600 hover:text-white']">
                  {{ user.esAdmin ? 'ADMINISTRADOR' : 'USUARIO' }}
                </button>
              </td>
            </tr>
            </tbody>
          </table>
        </div>
      </div>

      <div v-if="mostrarModal" class="fixed inset-0 bg-black/70 flex items-center justify-center z-50 p-4">
        <div class="bg-slate-800 rounded-xl border border-slate-700 shadow-2xl w-full max-w-md p-6 relative">
          <button @click="cerrarModal" class="absolute top-4 right-4 text-slate-400 hover:text-white">✕</button>

          <h2 class="text-2xl font-bold text-white mb-6">Nuevo Usuario Local</h2>

          <form @submit.prevent="crearUsuario">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-slate-400 mb-1">Usuario (Login)</label>
                <input v-model="form.usuario" type="text" required class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="ej: admin2" />
              </div>

              <div>
                <label class="block text-sm font-medium text-slate-400 mb-1">Email</label>
                <input v-model="form.email" type="email" class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="ej: admin2@metamapa.com" />
              </div>

              <div>
                <label class="block text-sm font-medium text-slate-400 mb-1">Nombre Real</label>
                <input v-model="form.nombre" type="text" class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="ej: Juan Perez" />
              </div>

              <div>
                <label class="block text-sm font-medium text-slate-400 mb-1">Contraseña</label>
                <input v-model="form.password" type="password" required class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="******" />
              </div>

              <div class="flex items-center gap-2 pt-2">
                <input v-model="form.esAdmin" type="checkbox" id="checkAdmin" class="w-4 h-4 rounded bg-slate-900 border-slate-600 text-indigo-600 focus:ring-indigo-500">
                <label for="checkAdmin" class="text-sm text-slate-300 select-none cursor-pointer">Otorgar permisos de Administrador</label>
              </div>
            </div>

            <div class="mt-8 flex justify-end gap-3">
              <button type="button" @click="cerrarModal" class="text-slate-400 hover:text-white font-medium px-4 py-2">Cancelar</button>
              <button type="submit" :disabled="creando" class="bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-2 px-6 rounded-lg transition-colors flex items-center gap-2">
                <span v-if="creando" class="animate-spin">⌛</span>
                {{ creando ? 'Creando...' : 'Crear Usuario' }}
              </button>
            </div>
          </form>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, reactive } from 'vue';
import axiosAdmin from '../api/axiosAdmin';

const usuarios = ref([]);
const busqueda = ref('');
const loading = ref(true);
const mostrarModal = ref(false);
const creando = ref(false);

const form = reactive({
  usuario: '',
  email: '',
  nombre: '',
  password: '',
  esAdmin: false
});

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

const cerrarModal = () => {
  mostrarModal.value = false;
  // Resetear form
  form.usuario = '';
  form.email = '';
  form.nombre = '';
  form.password = '';
  form.esAdmin = false;
};

const crearUsuario = async () => {
  creando.value = true;
  try {
    await axiosAdmin.post('/admin/usuarios', {
      usuario: form.usuario,
      email: form.email,
      nombre: form.nombre,
      password: form.password,
      esAdmin: form.esAdmin
    });

    alert("Usuario creado exitosamente.");
    cerrarModal();
    cargarUsuarios(); // Recargar lista
  } catch (error) {
    console.error(error);
    alert("Error al crear usuario: " + (error.response?.data || "Error desconocido"));
  } finally {
    creando.value = false;
  }
};

const toggleAdmin = async (user) => {
  const nuevoEstado = !user.esAdmin;
  const accion = nuevoEstado ? "dar permisos de Administrador a" : "quitar permisos de Administrador a";

  if(!confirm(`¿Estás seguro de ${accion} ${user.usuario}?`)) return;

  // Optimistic UI
  user.esAdmin = nuevoEstado;

  try {
    await axiosAdmin.patch(`/admin/usuarios/${user.id}/rol-admin`, { esAdmin: nuevoEstado });
  } catch (error) {
    user.esAdmin = !nuevoEstado; // Revertir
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