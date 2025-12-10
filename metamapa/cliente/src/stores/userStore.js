import { reactive } from 'vue';

// Función segura para leer el usuario sin romper la página
const getSafeUserData = () => {
    try {
        const data = localStorage.getItem('user_data');
        return data ? JSON.parse(data) : null;
    } catch (e) {
        console.error("⚠️ Error leyendo datos de usuario, limpiando...", e);
        localStorage.removeItem('user_data'); // Limpiamos para evitar loops
        return null;
    }
};

const state = reactive({
    user: getSafeUserData(),
    token: localStorage.getItem('admin_token') || null
});

export const userStore = reactive({
    // Getters
    get user() { return state.user },
    get token() { return state.token || localStorage.getItem('admin_token') },

    get isAuthenticated() {
        // Verificamos si existe el token en memoria o disco
        const t = state.token || localStorage.getItem('admin_token');
        return !!t;
    },

    get isAdmin() {
        return state.user?.esAdmin === true || state.user?.esAdmin === 'true';
    },

    // Acciones
    setUser(userData) {
        state.user = userData;
        if (userData.token) {
            state.token = userData.token;
            localStorage.setItem('admin_token', userData.token);
        }
        localStorage.setItem('user_data', JSON.stringify(userData));
    },

    clearUser() {
        state.user = null;
        state.token = null;
        localStorage.removeItem('admin_token');
        localStorage.removeItem('user_data');
    },

    // Compatibilidad
    hasRole(role) {
        if (role === 'ADMIN') return this.isAdmin;
        return false;
    }
});