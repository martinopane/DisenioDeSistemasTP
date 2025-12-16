<template>
  <div class="min-h-screen bg-slate-900 text-white p-6 relative">

    <transition name="slide-fade">
      <div v-if="notificacion.visible"
           :class="['fixed top-5 left-1/2 -translate-x-1/2 z-[2000] px-6 py-4 rounded-lg shadow-2xl flex items-center gap-3 min-w-[300px] border',
                    notificacion.tipo === 'error' ? 'bg-red-900/90 border-red-700 text-red-100' : 'bg-emerald-600/90 border-emerald-500 text-white']">
        <span class="text-2xl">{{ notificacion.tipo === 'error' ? '❌' : '✅' }}</span>
        <div>
          <h4 class="font-bold text-sm uppercase tracking-wider">{{ notificacion.titulo }}</h4>
          <p class="text-sm opacity-90">{{ notificacion.mensaje }}</p>
        </div>
        <button @click="notificacion.visible = false" class="ml-auto opacity-50 hover:opacity-100">✕</button>
      </div>
    </transition>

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

          <button @click="abrirModalCrear" class="bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-2 px-4 rounded-lg shadow-lg flex items-center gap-2 transition-transform hover:scale-105">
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
              <th class="p-4 font-medium">Edad</th>
              <th class="p-4 font-medium text-center">Acciones</th>
            </tr>
            </thead>
            <tbody class="divide-y divide-slate-700 text-sm">
            <tr v-if="loading" class="text-center"><td colspan="4" class="p-8 text-slate-500">Cargando usuarios...</td></tr>
            <tr v-else-if="usuariosFiltrados.length === 0" class="text-center"><td colspan="4" class="p-8 text-slate-500">No se encontraron usuarios.</td></tr>
            <tr v-else v-for="user in usuariosFiltrados" :key="user.id" class="hover:bg-slate-700/30 transition-colors group">
              <td class="p-4">
                <div class="font-bold text-white">{{ user.usuario }}</div>
                <div class="text-xs text-slate-500">{{ user.email }}</div>
              </td>
              <td class="p-4 text-slate-300">{{ user.nombreCompleto }}</td>

              <td class="p-4 text-slate-300">
                <span v-if="user.edad && user.edad !== 'N/A'" class="bg-slate-700 px-2 py-1 rounded text-xs text-indigo-300 border border-indigo-500/30">
                  {{ user.edad }}
                </span>
                <span v-else class="text-slate-600 italic text-xs">--</span>
              </td>

              <td class="p-4 text-center">
                <div class="flex items-center justify-center gap-3">
                  <button @click="toggleAdmin(user)"
                          :class="['px-4 py-1.5 rounded-full text-xs font-bold border transition-all shadow-sm',
                                     user.esAdmin ? 'bg-indigo-500 text-white border-indigo-400 hover:bg-indigo-600' : 'bg-slate-700 text-slate-400 border-slate-600 hover:bg-slate-600 hover:text-white']">
                    {{ user.esAdmin ? 'ADMINISTRADOR' : 'USUARIO' }}
                  </button>

                  <button @click="confirmarEliminacion(user)" class="text-slate-500 hover:text-red-400 hover:bg-red-400/10 rounded-full transition-all p-2" title="Eliminar usuario">
                    <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2">
                      <path stroke-linecap="round" stroke-linejoin="round" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                    </svg>
                  </button>
                </div>
              </td>
            </tr>
            </tbody>
          </table>
        </div>
      </div>

      <div v-if="mostrarModalCrear" class="fixed inset-0 bg-black/70 backdrop-blur-sm flex items-center justify-center z-50 p-4 transition-all">
        <div class="bg-slate-800 rounded-xl border border-slate-700 shadow-2xl w-full max-w-md p-6 relative animate-bounce-in">
          <button @click="cerrarModal" class="absolute top-4 right-4 text-slate-400 hover:text-white transition-colors">✕</button>

          <h2 class="text-2xl font-bold text-white mb-6">Nuevo Usuario Local</h2>

          <form @submit.prevent="crearUsuario">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-slate-400 mb-1">Usuario (Login)</label>
                <input v-model="form.usuario" type="text" required class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="ej: admin2" />
              </div>

              <div class="grid grid-cols-2 gap-4">
                <div>
                  <label class="block text-sm font-medium text-slate-400 mb-1">Email</label>
                  <input v-model="form.email" type="email" class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="correo@ejemplo.com" />
                </div>
                <div>
                  <label class="block text-sm font-medium text-slate-400 mb-1">Fecha Nacimiento</label>
                  <input v-model="form.fechaNacimiento" type="date" required class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" />
                </div>
              </div>

              <div class="grid grid-cols-2 gap-4">
                <div>
                  <label class="block text-sm font-medium text-slate-400 mb-1">Nombre</label>
                  <input v-model="form.nombre" type="text" class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="Nombre" />
                </div>
                <div>
                  <label class="block text-sm font-medium text-slate-400 mb-1">Apellido</label>
                  <input v-model="form.apellido" type="text" class="w-full bg-slate-900 border border-slate-600 rounded p-2 text-white focus:border-indigo-500 outline-none" placeholder="Apellido" />
                </div>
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
              <button type="button" @click="cerrarModal" class="text-slate-400 hover:text-white font-medium px-4 py-2 transition-colors">Cancelar</button>
              <button type="submit" :disabled="creando" class="bg-indigo-600 hover:bg-indigo-500 text-white font-bold py-2 px-6 rounded-lg transition-colors flex items-center gap-2 shadow-lg">
                <span v-if="creando" class="animate-spin">⌛</span>
                {{ creando ? 'Creando...' : 'Crear Usuario' }}
              </button>
            </div>
          </form>
        </div>
      </div>

      <div v-if="mostrarModalEliminar" class="fixed inset-0 bg-black/80 backdrop-blur-sm flex items-center justify-center z-50 p-4">
        <div class="bg-slate-800 rounded-xl border border-red-900/50 shadow-2xl w-full max-w-sm p-6 relative animate-bounce-in text-center">

          <div class="w-16 h-16 bg-red-900/30 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-8 w-8 text-red-500" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
            </svg>
          </div>

          <h3 class="text-xl font-bold text-white mb-2">¿Eliminar Usuario?</h3>
          <p class="text-slate-400 text-sm mb-6">
            Estás a punto de eliminar a <strong class="text-white">{{ usuarioAEliminar?.usuario }}</strong>.
            Esta acción no se puede deshacer y perderá el acceso inmediatamente.
          </p>

          <div class="flex justify-center gap-3">
            <button @click="cerrarModalEliminar" class="px-4 py-2 rounded-lg border border-slate-600 text-slate-300 hover:bg-slate-700 hover:text-white transition-colors">
              Cancelar
            </button>
            <button @click="ejecutarEliminacion" :disabled="eliminando" class="px-4 py-2 rounded-lg bg-red-600 hover:bg-red-500 text-white font-bold shadow-lg transition-colors flex items-center gap-2">
              <span v-if="eliminando" class="animate-spin">⌛</span>
              {{ eliminando ? 'Eliminando...' : 'Sí, Eliminar' }}
            </button>
          </div>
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

const mostrarModalCrear = ref(false);
const mostrarModalEliminar = ref(false);
const creando = ref(false);
const eliminando = ref(false);

const usuarioAEliminar = ref(null);

const notificacion = reactive({
  visible: false,
  titulo: '',
  mensaje: '',
  tipo: 'exito'
});

const form = reactive({
  usuario: '',
  email: '',
  nombre: '',
  apellido: '',
  fechaNacimiento: '',
  password: '',
  esAdmin: false
});


const mostrarNotificacion = (titulo, mensaje, tipo = 'exito') => {
  notificacion.titulo = titulo;
  notificacion.mensaje = mensaje;
  notificacion.tipo = tipo;
  notificacion.visible = true;
  setTimeout(() => notificacion.visible = false, 4000);
};

const abrirModalCrear = () => { mostrarModalCrear.value = true; };

const cerrarModal = () => {
  mostrarModalCrear.value = false;

  form.usuario = '';
  form.email = '';
  form.nombre = '';
  form.apellido = '';
  form.fechaNacimiento = '';
  form.password = '';
  form.esAdmin = false;
};


const cargarUsuarios = async () => {
  loading.value = true;
  try {
    const { data } = await axiosAdmin.get('/admin/usuarios');
    usuarios.value = data;
  } catch (error) {
    console.error("Error cargando usuarios:", error);
    mostrarNotificacion('Error', 'No se pudieron cargar los usuarios.', 'error');
  } finally {
    loading.value = false;
  }
};

const crearUsuario = async () => {
  creando.value = true;
  try {
    await axiosAdmin.post('/admin/usuarios', { ...form });
    mostrarNotificacion('¡Hecho!', `Usuario ${form.usuario} creado exitosamente.`);
    cerrarModal();
    cargarUsuarios();
  } catch (error) {
    console.error(error);
    mostrarNotificacion('Error', error.response?.data || "Error al crear usuario", 'error');
  } finally {
    creando.value = false;
  }
};

const toggleAdmin = async (user) => {

  const nuevoEstado = !user.esAdmin;
  user.esAdmin = nuevoEstado;

  try {
    await axiosAdmin.patch(`/admin/usuarios/${user.id}/rol-admin`, { esAdmin: nuevoEstado });


    mostrarNotificacion('Permisos Actualizados', `Rol de ${user.usuario} modificado a ${nuevoEstado ? 'Administrador' : 'Usuario'}.`);
  } catch (error) {
    user.esAdmin = !nuevoEstado;

    if (error.response && error.response.status === 400) {
      mostrarNotificacion('Acción Bloqueada', error.response.data, 'error');
    } else {
      mostrarNotificacion('Error', 'No se pudo cambiar el rol.', 'error');
    }
  }
};


const confirmarEliminacion = (user) => {
  usuarioAEliminar.value = user;
  mostrarModalEliminar.value = true;
};

const cerrarModalEliminar = () => {
  mostrarModalEliminar.value = false;
  usuarioAEliminar.value = null;
};

const ejecutarEliminacion = async () => {
  if (!usuarioAEliminar.value) return;

  eliminando.value = true;
  const user = usuarioAEliminar.value;

  try {
    await axiosAdmin.delete(`/admin/usuarios/${user.id}`);

    usuarios.value = usuarios.value.filter(u => u.id !== user.id);

    mostrarNotificacion('Usuario Eliminado', `El usuario ${user.usuario} ha sido borrado correctamente.`);
    cerrarModalEliminar();
  } catch (error) {
    console.error("Error al eliminar:", error);
    // --- MODIFICADO: Manejo específico de error 400 ---
    if (error.response && error.response.status === 400) {
      mostrarNotificacion('Acción Bloqueada', error.response.data, 'error');
    } else {
      mostrarNotificacion('Error', 'No se pudo eliminar el usuario.', 'error');
    }
  } finally {
    eliminando.value = false;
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

<style scoped>

.slide-fade-enter-active, .slide-fade-leave-active {
  transition: all 0.3s ease;
}
.slide-fade-enter-from, .slide-fade-leave-to {
  transform: translate(-50%, -20px);
  opacity: 0;
}


@keyframes bounceIn {
  0% { transform: scale(0.9); opacity: 0; }
  100% { transform: scale(1); opacity: 1; }
}
.animate-bounce-in {
  animation: bounceIn 0.2s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}
</style>