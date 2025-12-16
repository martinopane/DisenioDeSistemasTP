<template>
  <div class="min-h-screen flex items-center justify-center bg-slate-900 px-4">
    <div class="max-w-md w-full bg-slate-800 p-8 rounded-xl shadow-2xl border border-slate-700 transition-all duration-500">

      <div class="text-center mb-8">
        <h2 class="text-3xl font-extrabold text-white">Iniciar Sesión</h2>
        <p class="mt-2 text-sm text-slate-400">Bienvenido a MetaMapa</p>
      </div>

      <div class="space-y-4">
        <button
            @click="loginKeycloak"
            class="group relative w-full flex justify-center items-center py-4 px-4 border border-transparent text-base font-bold rounded-lg text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 transition-all shadow-lg hover:shadow-indigo-500/30"
        >
          <span class="absolute left-0 inset-y-0 flex items-center pl-4">
            <svg class="h-6 w-6 text-indigo-300 group-hover:text-white transition-colors" fill="currentColor" viewBox="0 0 20 20">
              <path d="M10 2a6 6 0 00-6 6v3.586l-.707.707A1 1 0 004 14h12a1 1 0 00.707-1.707L16 11.586V8a6 6 0 00-6-6zM10 18a3 3 0 01-3-3h6a3 3 0 01-3 3z" />
            </svg>
          </span>
          Ingresar con SSO
        </button>
      </div>

      <div class="relative mt-8 mb-4">
        <div class="absolute inset-0 flex items-center" aria-hidden="true">
          <div class="w-full border-t border-slate-600"></div>
        </div>
        <div class="relative flex justify-center">
          <button
              @click="mostrarAdminForm = !mostrarAdminForm"
              class="px-4 py-1 bg-slate-800 text-sm text-slate-400 hover:text-white hover:bg-slate-700 rounded-full transition-all border border-slate-700 hover:border-slate-500 flex items-center gap-2 cursor-pointer focus:outline-none focus:ring-2 focus:ring-slate-500"
          >
            <span>Acceso Local </span>
            <svg
                class="w-4 h-4 transition-transform duration-300"
                :class="mostrarAdminForm ? 'rotate-180' : ''"
                fill="none" stroke="currentColor" viewBox="0 0 24 24"
            >
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path>
            </svg>
          </button>
        </div>
      </div>

      <transition
          enter-active-class="transition ease-out duration-300"
          enter-from-class="opacity-0 -translate-y-2 scale-95"
          enter-to-class="opacity-100 translate-y-0 scale-100"
          leave-active-class="transition ease-in duration-200"
          leave-from-class="opacity-100 translate-y-0 scale-100"
          leave-to-class="opacity-0 -translate-y-2 scale-95"
      >
        <form v-if="mostrarAdminForm" class="space-y-5 bg-slate-800/50 pt-2" @submit.prevent="loginAdmin">

          <div class="rounded-md shadow-sm space-y-4">
            <div>
              <label for="username" class="block text-xs font-medium text-slate-400 mb-1 ml-1">Usuario Admin</label>
              <input v-model="form.usuario" id="username" name="username" type="text" required
                     class="appearance-none relative block w-full px-3 py-3 border border-slate-600 placeholder-slate-600 text-white bg-slate-900/50 rounded-lg focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent sm:text-sm transition-all"
                     placeholder="Ej: admin" />
            </div>

            <div>
              <label for="password" class="block text-xs font-medium text-slate-400 mb-1 ml-1">Contraseña</label>
              <div class="relative">
                <input
                    v-model="form.password"
                    id="password"
                    name="password"
                    :type="mostrarPassword ? 'text' : 'password'"
                    required
                    class="appearance-none relative block w-full px-3 py-3 border border-slate-600 placeholder-slate-600 text-white bg-slate-900/50 rounded-lg focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent sm:text-sm pr-10 transition-all"
                    placeholder="••••••••"
                />

                <button
                    type="button"
                    @click="mostrarPassword = !mostrarPassword"
                    class="absolute inset-y-0 right-0 pr-3 flex items-center text-slate-500 hover:text-white cursor-pointer transition-colors focus:outline-none"
                >
                  <svg v-if="mostrarPassword" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
                  </svg>
                  <svg v-else class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.542-7a10.05 10.05 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.88 9.88l-3.29-3.29m7.532 7.532l3.29 3.29M3 3l3.59 3.59m0 0A9.953 9.953 0 0112 5c4.478 0 8.268 2.943 9.542 7a10.057 10.057 0 01-1.564 3.029m-5.858-.908a3 3 0 11-4.243-4.243m4.242 4.242L21 21" />
                  </svg>
                </button>
              </div>
            </div>

            <div class="text-right">
              <router-link to="/recuperar-password" class="text-xs text-indigo-400 hover:text-indigo-300 transition-colors">
                ¿Olvidaste tu contraseña?
              </router-link>
            </div>
          </div>

          <div>
            <button type="submit" :disabled="loading" class="group relative w-full flex justify-center py-3 px-4 border border-slate-600 text-sm font-medium rounded-lg text-slate-300 bg-slate-800 hover:bg-slate-700 hover:text-white focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-slate-500 transition-all disabled:opacity-50">
              <span v-if="loading" class="absolute left-0 inset-y-0 flex items-center pl-3">
                <svg class="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
              </span>
              {{ loading ? 'Ingresando...' : 'Acceder al Panel' }}
            </button>
          </div>

          <p v-if="error" class="text-center text-red-400 text-sm font-bold bg-red-900/20 p-2 rounded border border-red-900/50 animate-pulse">
            {{ error }}
          </p>
        </form>
      </transition>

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
const mostrarPassword = ref(false);
const mostrarAdminForm = ref(false); // <--- Nuevo estado para colapsar/expandir

const loginKeycloak = async () => {
  await loginKc();
};

const loginAdmin = async () => {
  loading.value = true;
  error.value = '';
  try {
    const { data } = await axiosAdmin.post('/api/auth/login-local', form.value);

    if (data.success) {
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