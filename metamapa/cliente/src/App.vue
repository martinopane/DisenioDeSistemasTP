<template>
  <div class="min-h-screen flex flex-col font-sans bg-[#0f172a] text-slate-300">

    <header class="bg-slate-900 text-white p-5 shadow-lg sticky top-0 z-50 border-b border-slate-800">
      <div class="container mx-auto flex flex-col md:flex-row justify-between items-center gap-4">

        <router-link to="/" class="text-2xl font-bold text-white hover:text-indigo-400 transition flex items-center gap-2">
          <span>🌍</span> Metamapa
        </router-link>

        <nav class="flex flex-col md:flex-row items-center gap-6">

          <router-link to="/novedades" class="nav-link flex items-center gap-1">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z"></path></svg>
            Novedades
          </router-link>

          <router-link to="/colecciones" class="nav-link">Colecciones</router-link>

          <router-link to="/mapa" class="nav-link">Ver Mapa</router-link>

          <router-link to="/estadisticas" class="nav-link">Estadisticas</router-link>

          <router-link v-if="userStore.isAuthenticated" to="/mis-hechos" class="nav-link text-indigo-300 hover:text-indigo-100">
            📁  Mis Aportes
          </router-link>

          <router-link
              to="/nuevo-hecho"
              class="bg-indigo-600 hover:bg-indigo-500 text-white text-sm font-bold py-2 px-4 rounded-md transition shadow transform hover:-translate-y-0.5 flex items-center gap-2"
          >
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"></path></svg>
            Reportar Hecho
          </router-link>

          <div v-if="userStore.isAuthenticated" class="flex items-center gap-4 ml-4 border-l border-slate-700 pl-4 animate-fade-in">
            <div class="text-right hidden md:block leading-tight">
              <span class="block text-sm font-bold text-white">
                {{ userStore.user?.nombre || 'Usuario' }}
              </span>
              <span class="block text-xs text-indigo-400 truncate max-w-[150px]" :title="userStore.user?.email">
                {{ userStore.user?.email }}
              </span>
            </div>

            <router-link
                v-if="userStore.hasRole('ADMIN')"
                to="/admin"
                class="p-2 text-red-400 hover:text-red-200 transition rounded-full hover:bg-red-900/30"
                title="Panel Administración"
            >
              <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
              </svg>
            </router-link>

            <button @click="hacerLogout" class="text-sm text-red-400 hover:text-red-300 font-semibold transition">
              Salir
            </button>
          </div>

          <router-link
              v-else
              to="/login"
              class="bg-indigo-600 hover:bg-indigo-700 text-white font-semibold py-2 px-5 rounded-lg transition shadow-lg hover:shadow-indigo-500/30 border border-transparent hover:border-indigo-400"
          >
            Iniciar Sesión
          </router-link>

        </nav>
      </div>
    </header>

    <main class="flex-grow relative flex flex-col">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>

    <footer class="bg-slate-900 text-slate-500 py-6 mt-auto border-t border-slate-800 z-10">
      <div class="container mx-auto text-center text-sm">
        &copy; 2025 Metamapa - TP Diseño de Sistemas
      </div>
    </footer>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { getUser, logout, mgr, isLoggedIn } from './auth/authService';
import { useRouter } from 'vue-router';
import { userStore } from './stores/userStore';
import axiosClient from './api/axiosClient'; // Importante: Usamos Client para ruta pública
import axiosAdmin from './api/axiosAdmin';

const usuario = ref(null);
const router = useRouter();

// --- NUEVA FUNCIÓN DE SINCRONIZACIÓN ---
const sincronizarConBackend = async (kcUser) => {
  try {
    // Llamamos al backend para ver qué rol tiene este usuario en nuestra BD
    const { data } = await axiosClient.post('/auth/sincronizar-keycloak', {
      keycloakId: kcUser.profile.sub, // ID único de Keycloak
      username: kcUser.profile.preferred_username || kcUser.profile.name,
      email: kcUser.profile.email
    });

    console.log("🔄 Sincronización Backend:", data);

    // Actualizamos el store con la verdad del backend (data.esAdmin)
    userStore.setUser({
      nombre: kcUser.profile.preferred_username || kcUser.profile.name,
      email: kcUser.profile.email,
      esAdmin: data.esAdmin, // <--- AQUÍ TOMAMOS EL VALOR REAL DE LA BD
      token: kcUser.access_token
    });

  } catch (error) {
    console.error("⚠️ Error sincronizando usuario con backend:", error);
    // Fallback por si el backend está caído
    userStore.setUser({
      nombre: kcUser.profile.preferred_username,
      email: kcUser.profile.email,
      esAdmin: false,
      token: kcUser.access_token
    });
  }
};
// ---------------------------------------

const hacerLogout = async () => {
  console.log("🟠 Cerrando sesión...");
  userStore.clearUser();

  try {
    // Logout opcional en backend
    await axiosAdmin.post('/auth/logout');
  } catch(e) {}

  if (await isLoggedIn()) {
    await logout();
  } else {
    router.push('/login');
  }
};


onMounted(async () => {
  // 1. Verificar si hay sesión activa al cargar la página (Keycloak)
  if (await isLoggedIn()) {
    usuario.value = await getUser();
    console.log("✅ Usuario Keycloak detectado:", usuario.value?.profile?.email);

    // Llamamos a la sincronización en lugar de setear directamente
    await sincronizarConBackend(usuario.value);
  } else {
    console.log("⚪ No hay sesión activa de Keycloak.");
  }

  // 2. Configurar listeners de Keycloak
  mgr.events.addUserLoaded(async (user) => {
    console.log("✅ Evento: Usuario cargado (Login exitoso)", user);
    usuario.value = user;
    await sincronizarConBackend(user);
  });

  mgr.events.addUserUnloaded(() => {
    console.log("👋 Evento: Usuario desconectado");
    usuario.value = null;
    userStore.clearUser();
    router.push('/');
  });
});
</script>

<style scoped>
.nav-link {
  @apply text-slate-300 hover:text-white transition duration-300 font-medium cursor-pointer hover:underline decoration-indigo-500 decoration-2 underline-offset-4;
}
.router-link-active {
  @apply text-indigo-400 font-bold;
}
.animate-fade-in {
  animation: fadeIn 0.5s ease-out;
}
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(-5px); }
  to { opacity: 1; transform: translateY(0); }
}
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>