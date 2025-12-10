import { createApp } from 'vue';
import App from './App.vue';
import router from './router';
import { getUser, login } from './auth/authService';
import './style.css';

const app = createApp(App);

/*
// Añadir guard global para rutas que requieran auth
router.beforeEach(async (to, from, next) => {
    const requiresAuth = to.meta && to.meta.requiresAuth;
    if (!requiresAuth) return next();

    const user = await getUser();
    if (user && !user.expired) {
        return next();
    }
    // disparar login (redirección a Keycloak con PKCE)
    await login();
    // no llamar next() porque el login redirige
});


 */
// Montar App
app.use(router);
app.mount('#app');

// Ejemplo de uso en componentes
/*
import { login, logout, getUser } from './auth/authService';
await login(); // redirige
await logout(); // logout
const user = await getUser(); // objeto con claims
*/