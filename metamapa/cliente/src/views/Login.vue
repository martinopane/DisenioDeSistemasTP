<template>
  <div class="min-h-screen flex items-center justify-center bg-slate-900 px-4">
    <div class="max-w-md w-full space-y-8 bg-slate-800 p-8 rounded-xl shadow-2xl border border-slate-700">

      <div class="text-center">
        <h2 class="text-3xl font-extrabold text-white">Iniciar Sesión</h2>
        <p class="mt-2 text-sm text-slate-400">Selecciona tu método de acceso</p>
      </div>

      <div class="space-y-4">
        <button
            @click="loginKeycloak"
            class="group relative w-full flex justify-center py-3 px-4 border border-transparent text-sm font-medium rounded-md text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 transition-all"
        >
          <span class="absolute left-0 inset-y-0 flex items-center pl-3">
            <svg class="h-5 w-5 text-indigo-500 group-hover:text-indigo-400" fill="currentColor" viewBox="0 0 20 20">
              <path d="M10 2a6 6 0 00-6 6v3.586l-.707.707A1 1 0 004 14h12a1 1 0 00.707-1.707L16 11.586V8a6 6 0 00-6-6zM10 18a3 3 0 01-3-3h6a3 3 0 01-3 3z" />
            </svg>
          </span>
          Ingresar con Keycloak (Ciudadano)
        </button>
      </div>

      <div class="relative">
        <div class="absolute inset-0 flex items-center"><div class="w-full border-t border-slate-600"></div></div>
        <div class="relative flex justify-center text-sm">
          <span class="px-2 bg-slate-800 text-slate-400">O administración local</span>
        </div>
      </div>

      <form class="mt-8 space-y-6" @submit.prevent="loginAdmin">
        <div class="rounded-md shadow-sm -space-y-px">
          <div>
            <label for="username" class="sr-only">Usuario</label>
            <input v-model="form.usuario" id="username" name="username" type="text" required class="appearance-none rounded-none relative block w-full px-3 py-2 border border-slate-600 placeholder-slate-500 text-white bg-slate-900 rounded-t-md focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 focus:z-10 sm:text-sm" placeholder="Usuario Admin" />
          </div>
          <div>
            <label for="password" class="sr-only">Contraseña</label>
            <input v-model="form.password" id="password" name="password" type="password" required class="appearance-none rounded-none relative block w-full px-3 py-2 border border-slate-600 placeholder-slate-500 text-white bg-slate-900 rounded-b-md focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 focus:z-10 sm:text-sm" placeholder="Contraseña" />
          </div>
        </div>

        <div>
          <button type="submit" :disabled="loading" class="group relative w-full flex justify-center py-3 px-4 border border-transparent text-sm font-medium rounded-md text-white bg-slate-600 hover:bg-slate-500 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-slate-500 transition-all disabled:opacity-50">
            <span v-if="loading" class="absolute left-0 inset-y-0 flex items-center pl-3">
              <svg class="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
            </span>
            {{ loading ? 'Ingresando...' : 'Acceso Administrativo' }}
          </button>
        </div>

        <p v-if="error" class="text-center text-red-400 text-sm font-bold">{{ error }}</p>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { login as loginKc } from '../auth/authService';
import axiosAdmin from '../api/axiosAdmin';
import { userStore } from '../stores/userStore';

const router = useRouter();
const loading = ref(false);
const error = ref('');
const form = ref({ usuario: '', password: '' });

const loginKeycloak = async () => {
  await loginKc();
};

const loginAdmin = async () => {
  loading.value = true;
  error.value = '';
  try {
    const { data } = await axiosAdmin.post('/api/auth/login-local', form.value);

    if (data.success) {
      // FIX 1: Usar data.email si existe, sino el usuario. NO usar el hardcodeado.
      userStore.setUser({
        nombre: data.usuario,
        email: data.email || form.value.usuario,
        esAdmin: data.esAdmin,
        token: data.token,
        perfilCompleto: data.perfilCompleto
      });

      if (data.perfilCompleto === false) {
        router.push('/completar-perfil');
      } else {
        // FIX 2: Redirección condicional
        if (data.esAdmin) {
          router.push('/admin');
        } else {
          router.push('/novedades');
        }
      }
    }
  } catch (e) {
    console.error(e);
    error.value = e.response?.data || "Credenciales incorrectas o error de servidor.";
  } finally {
    loading.value = false;
  }
};
</script>