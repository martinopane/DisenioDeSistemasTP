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
import SolicitudesEliminacion from './views/SolicitudesEliminacion.vue';
import { userStore } from './stores/userStore';
import Estadisticas from './views/Estadisticas.vue';
import EstadisticasDetalle from './views/EstadisticasDetalle.vue';
import MisHechos from './views/MisHechos.vue';
import EditarHecho from './views/EditarHecho.vue';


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
    meta: { requiresAuth: true, roles: ['ADMIN'] }
  },


  { path: '/admin',
    name: 'AdminPanel',
    component: () => import('./views/AdminPanel.vue'),
    meta: { requiresAuth: true, roles: ['ADMIN'] }
  },

  {
    path: '/mis-hechos',
    name: 'MisHechos',
    component: MisHechos,
    meta: { requiresAuth: true }
  },

  {
    path: '/editar-hecho/:id',
    name: 'EditarHecho',
    component: EditarHecho,
    meta: { requiresAuth: true }
  },

  {
    path: '/admin/usuarios',
    name: 'GestionUsuarios',
    component: () => import('./views/GestionUsuarios.vue'),
    meta: { requiresAuth: true, roles: ['ADMIN'] }
  },


  {
    path: '/admin/revision-hechos',
    name: 'RevisionHechos',
    component: () => import('./views/RevisionHechos.vue'),
    meta: { requiresAuth: true, roles: ['ADMIN'] }
  },

  {
    path: '/admin/solicitudes-view', // La URL que pusimos en el botón
    name: 'SolicitudesEliminacion',
    component: SolicitudesEliminacion
  },
  {
    path: '/nuevo-hecho',
    name: 'CrearHecho',
    component: CrearHecho,
    meta: { requiresAuth: false }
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
    meta: { requiresAuth: true, roles: ['ADMIN'] } // <--- PRIVADO (Solo este fuerza login)
  },
  {
    path: '/estadisticas',
    name: 'Estadisticas',
    component: Estadisticas,
    meta: { requiresAuth: false } // <--- PÚBLICO
  },
  {
    path: '/estadisticas/categorias/:id',
    name: 'EstadisticasDetalleCategoria',
    component: EstadisticasDetalle,
    meta: { requiresAuth: false } // <--- PÚBLICO
  },
  {
    path: '/estadisticas/colecciones/:id',
    name: 'EstadisticasDetalleColeccion',
    component: EstadisticasDetalle,
    meta: { requiresAuth: false } // <--- PÚBLICO
  }

];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

router.beforeEach(async (to, from, next) => {
  // 1. Verificar autenticación básica con Keycloak
  const isAuthenticated = await authService.isLoggedIn();

  if (to.meta.requiresAuth && !isAuthenticated) {
    authService.login();
    return;
  }


  if (isAuthenticated && !userStore.user) {
    try {
      await userStore.fetchProfile();
    } catch (e) {
      console.error("No se pudo cargar el perfil al navegar", e);
    }
  }

  // 3. Verificar Roles
  if (to.meta.roles && to.meta.roles.length > 0) {
    const roleRequired = to.meta.roles[0];

    const hasRole = userStore.hasRole(roleRequired);

    if (!hasRole) {
      alert("Acceso denegado: No tienes permisos suficientes.");
      next('/');
      return;
    }
  }

  next();
});

export default router;