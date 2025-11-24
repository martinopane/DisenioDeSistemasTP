import { createRouter, createWebHistory } from 'vue-router';
import Home from './views/Home.vue';
import Colecciones from './views/Colecciones.vue';
import Mapa from './views/Mapa.vue';
import Callback from './views/Callback.vue';
import CrearHecho from './views/CrearHecho.vue';
import FeedHechos from './views/FeedHechos.vue';
import ExplorarView from './views/explorar.vue';
import authService from './auth/authService';
import CrearColeccion from './views/CrearColeccion.vue';

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: { requiresAuth: false } // <--- PÚBLICO
  },
  {
    path: '/colecciones',
    name: 'Colecciones',
    component: Colecciones,
    meta: { requiresAuth: false } // <--- PÚBLICO
  },

  {
    path: '/colecciones/:handle/explorar',
    name: 'ExplorarColeccion',
    component: ExplorarView,
    props: true,
    meta: { requiresAuth: false }
  },

  {
    path: '/admin/crear-coleccion',
    name: 'CrearColeccion',
    component: CrearColeccion,
    meta: { requiresAuth: true, roles: ['ADMIN'] } // Protegido
  },


  { path: '/admin',
    name: 'AdminPanel',
    component: () => import('./views/AdminPanel.vue'),
    meta: { requiresAuth: true, roles: ['admin'] }
  },

  {
    path: '/nuevo-hecho',
    name: 'CrearHecho',
    component: CrearHecho,
    meta: { requiresAuth: false } // <--- PRIVADO
  },

  {
    path: '/novedades',
    name: 'FeedHechos',
    component: FeedHechos,
    meta: { requiresAuth: false } // <--- PÚBLICO
  },

  {
    path: '/mapa',
    name: 'Mapa',
    component: Mapa,
    meta: { requiresAuth: false } // <--- PÚBLICO
  },


  {
    path: '/callback',
    name: 'Callback',
    component: Callback,
    meta: { requiresAuth: false } // <--- PÚBLICO (Necesario para recibir el token)
  },
  {
    path: '/admin',
    name: 'AdminPanel',
    component: () => import('./views/AdminPanel.vue'),
    meta: { requiresAuth: true, roles: ['admin'] } // <--- PRIVADO (Solo este fuerza login)
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

router.beforeEach(async (to, from, next) => {
  // Verificar si el usuario está logueado (sin forzar login todavía)
  const isAuthenticated = await authService.isLoggedIn();

  // 1. Si la ruta requiere autenticación y NO estamos logueados -> Login forzoso
  if (to.meta.requiresAuth && !isAuthenticated) {
    authService.login();
    return;
  }

  // 2. Si la ruta requiere roles específicos (ej. Admin)
  if (to.meta.roles && to.meta.roles.length > 0) {
    const hasRole = await authService.hasResourceRole(to.meta.roles[0]);
    if (!hasRole) {
      alert("Acceso denegado: No tienes permisos suficientes.");
      next('/'); // Volver al home si no tiene permiso
      return;
    }
  }

  // 3. Si es pública o ya está autenticado -> Pasar
  next();
});

export default router;