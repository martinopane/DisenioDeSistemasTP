<template>
  <div class="min-h-screen flex flex-col items-center justify-center bg-[#0f172a] text-white p-4">

    <div v-if="!error" class="text-center">
      <div class="animate-spin rounded-full h-16 w-16 border-t-4 border-b-4 border-indigo-500 mx-auto mb-6"></div>
      <h2 class="text-2xl font-bold mb-2">Sincronizando...</h2>
      <p class="text-slate-400">Verificando estado de la cuenta...</p>
    </div>

    <div v-else class="max-w-md bg-slate-800 p-8 rounded-lg shadow-lg border border-red-500/30 text-center">
      <div class="text-red-500 mb-4">
        <svg xmlns="http://www.w3.org/2000/svg" class="h-16 w-16 mx-auto" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
        </svg>
      </div>
      <h3 class="text-xl font-bold text-white mb-2">Error de Sincronización</h3>
      <p class="text-slate-300 mb-6 break-words text-sm">{{ error }}</p>

      <button @click="irAlHome" class="w-full bg-indigo-600 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded transition">
        Volver al Inicio
      </button>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { handleCallback, getUser } from '../auth/authService';
import axiosClient from '../api/axiosClient';
import { userStore } from '../stores/userStore';

const router = useRouter();
const error = ref(null);

onMounted(async () => {
  try {

    await handleCallback();


    const oidcUser = await getUser();
    if (!oidcUser) throw new Error("No se pudo obtener la información del usuario de Keycloak.");

    const profile = oidcUser.profile;


    const payload = {
      keycloakId: profile.sub,
      username: profile.preferred_username || profile.name || 'Usuario',
      email: profile.email || 'no-email@example.com'
    };


    const { data } = await axiosClient.post('/auth/sincronizar-keycloak', payload);

    if (data.success) {

      userStore.setUser({
        nombre: data.usuario,
        email: payload.email,
        esAdmin: data.esAdmin,
        perfilCompleto: data.perfilCompleto,
        token: oidcUser.access_token
      });


      if (data.perfilCompleto === false) {
        router.push('/completar-perfil');
      } else {
        router.push('/');
      }
    } else {
      throw new Error(data.mensaje || "Error en sincronización con backend.");
    }

  } catch (err) {
    console.error("Error en callback/sincronización:", err);


    if (err.message && (err.message.includes("No matching state") || err.message.includes("No state in response"))) {
      console.warn("Estado de login perdido. Redirigiendo al login...");
      router.push('/login');
    } else {
      error.value = err.message || "Error procesando el ingreso.";
    }
  }
});

const irAlHome = () => {
  router.push('/');
};
</script>