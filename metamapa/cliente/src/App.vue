
<template>
  <div class="min-h-screen flex flex-col font-sans bg-[#0f172a] text-slate-300">

    <header class="bg-slate-900 text-white p-5 shadow-lg sticky top-0 z-50">
      <div class="container mx-auto flex flex-col md:flex-row justify-between items-center">

        <router-link to="/" class="text-2xl font-bold text-white mb-4 md:mb-0 hover:text-indigo-400 transition flex items-center gap-2">
          <span>🌍</span> Metamapa
        </router-link>

        <nav class="flex flex-col md:flex-row items-center space-y-4 md:space-y-0 md:space-x-6">
          <router-link to="/colecciones" class="nav-link">Colecciones</router-link>
          <router-link to="/mapa" class="nav-link">Ver Mapa</router-link>

          <div v-if="usuario" class="flex items-center space-x-4 ml-4 border-l border-slate-700 pl-4 animate-fade-in">
            <div class="text-right hidden md:block">
              <span class="block text-sm font-bold text-white">{{ usuario.profile.given_name || usuario.profile.name }}</span>
              <span class="block text-xs text-indigo-400 truncate max-w-[150px]">{{ usuario.profile.email }}</span>
            </div>

            <router-link to="/admin" class="p-2 text-slate-400 hover:text-white transition" title="Administración">
              <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
              </svg>
            </router-link>

            <button @click="hacerLogout" class="bg-red-600 hover:bg-red-700 text-white font-semibold py-2 px-4 rounded-lg transition text-sm">
              Salir
            </button>
          </div>

          <button v-else @click="hacerLogin" class="bg-indigo-600 hover:bg-indigo-700 text-white font-semibold py-2 px-5 rounded-lg transition shadow-lg hover:shadow-indigo-500/30">
            Iniciar Sesión
          </button>
        </nav>
      </div>
    </header>

    <main class="flex-grow relative flex flex-col">
      <router-view />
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
import { getUser, login, logout, mgr, isLoggedIn } from './auth/authService';
import { useRouter } from 'vue-router';

const usuario = ref(null);
const router = useRouter();

// Funciones Wrapper para el template
const hacerLogin = async () => {
  console.log("Iniciando login...");
  await login(); // Llama a Keycloak
};

const hacerLogout = async () => {
  console.log("Cerrando sesión...");
  await logout();
};

onMounted(async () => {
  // 1. Chequear si ya existe sesión al cargar
  if (await isLoggedIn()) {
    usuario.value = await getUser();
    console.log("Usuario recuperado:", usuario.value);
  }

  // 2. Escuchar eventos de oidc-client (login exitoso, token expirado)
  mgr.events.addUserLoaded((user) => {
    console.log("Evento: Usuario cargado", user);
    usuario.value = user;
  });

  mgr.events.addUserUnloaded(() => {
    console.log("Evento: Usuario descargado");
    usuario.value = null;
    router.push('/');
  });
});
</script>

<style scoped>
.nav-link {
  @apply text-gray-300 hover:text-white transition duration-300 font-medium cursor-pointer;
}
.router-link-active {
  @apply text-indigo-400 font-bold;
}
.animate-fade-in {
  animation: fadeIn 0.5s ease-out;
}
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}
</style>