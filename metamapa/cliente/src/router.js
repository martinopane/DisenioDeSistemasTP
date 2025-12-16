import { createRouter, createWebHistory } from 'vue-router';
import Home from './views/Home.vue';
import Login from './views/Login.vue';
import Callback from './views/Callback.vue';
import AdminPanel from './views/AdminPanel.vue';
import GestionUsuarios from './views/GestionUsuarios.vue';
import CrearColeccion from './views/CrearColeccion.vue';
import Colecciones from './views/Colecciones.vue';
import Mapa from './views/Mapa.vue';
import MisHechos from './views/MisHechos.vue';
import CrearHecho from './views/CrearHecho.vue';
import EditarHecho from './views/EditarHecho.vue';
import FeedHechos from './views/FeedHechos.vue';
import RevisionHechos from './views/RevisionHechos.vue';
import SolicitudesEliminacion from './views/SolicitudesEliminacion.vue';
import Estadisticas from './views/Estadisticas.vue';
import explorar from './views/explorar.vue';
import ModificarColeccion from './views/ModificarColeccion.vue';

import { userStore } from './stores/userStore';
import AgregarFuentes from './views/AgregarFuentes.vue';
import Busqueda from './views/Busqueda.vue';
import EstadisticasDetalle from './views/EstadisticasDetalle.vue';
import BusquedaColeccion from './views/BusquedaColeccion.vue';
import CompletarPerfil from './views/CompletarPerfil.vue';
import RecuperarPassword from './views/RecuperarPassword.vue';

const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/login', name: 'Login', component: Login },
  { path: '/callback', name: 'Callback', component: Callback },

  // Rutas Públicas
  { path: '/mapa', name: 'Mapa', component: Mapa },
  { path: '/colecciones', name: 'Colecciones', component: Colecciones },
  { path: '/explorar/:handle', name: 'Explorar', component: explorar },
  { path: '/estadisticas', name: 'Estadisticas', component: Estadisticas },
  { path: '/estadisticas/categorias/:id', name: 'EstadisticasCategoria', component: EstadisticasDetalle},
  { path: '/estadisticas/colecciones/:id', name: 'EstadisticasColeccion', component: EstadisticasDetalle},
  { path: '/novedades', name: 'Novedades', component: FeedHechos },
  {
    path: '/mis-hechos',
    name: 'MisHechos',
    component: MisHechos,
    meta: { requiresAuth: true }
  },
  {
    path: '/nuevo-hecho',
    name: 'CrearHecho',
    component: CrearHecho

  },
  { path: '/recuperar-password',
    name: 'RecuperarPassword',
    component: RecuperarPassword },


  {
    path: '/completar-perfil',
    name: 'CompletarPerfil',
    component: CompletarPerfil,
    meta: { requiresAuth: true }
  },

  {
    path: '/editar-hecho/:id',
    name: 'EditarHecho',
    component: EditarHecho,
    meta: { requiresAuth: true }
  },
  {
    path: '/solicitudes',
    name: 'Solicitudes',
    component: SolicitudesEliminacion,
    meta: { requiresAdmin: true }
  },


  {
    path: '/busqueda',
    name: 'Busqueda',
    component: Busqueda
  },

  {
    path: '/busqueda/:handle',
    name: 'BusquedaColeccion',
    component: BusquedaColeccion
  },

  // Rutas Admin
  {
    path: '/admin',
    name: 'AdminPanel',
    component: AdminPanel,
    meta: { requiresAdmin: true }
  },
  {
    path: '/admin/gestion-usuarios',
    name: 'GestionUsuarios',
    component: GestionUsuarios,
    meta: { requiresAdmin: true }
  },

  {
    path: '/admin/modificar-coleccion/:handle',
    name: 'ModificarColeccion',
    component: ModificarColeccion,
    meta: { requiresAdmin: true }
  },

  {
    path: '/admin/crear-coleccion',
    name: 'CrearColeccion',
    component: CrearColeccion,
    meta: { requiresAdmin: true }
  },
  {
    path: '/admin/revision-hechos',
    name: 'RevisionHechos',
    component: RevisionHechos,
    meta: { requiresAdmin: true }
  },
  {
    path: '/admin/administrar-fuentes',
    name: 'AdministracionFuentes',
    component: AgregarFuentes,
    meta: { requiresAdmin: true }
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});


router.beforeEach((to, from, next) => {
  // Verificar Admin
  if (to.meta.requiresAdmin) {
    if (!userStore.isAuthenticated || !userStore.isAdmin) {
      return next('/login'); // Va al login interno, NO a Keycloak
    }
  }


  if (to.meta.requiresAuth) {
    if (!userStore.isAuthenticated) {
      return next('/login');
    }
  }

  next();
});

export default router;