import { reactive } from 'vue';

const getSafeUserData = () => {
    try {
        const data = localStorage.getItem('user_data');
        return data ? JSON.parse(data) : null;
    } catch (e) {
        console.error("⚠️ Error leyendo datos de usuario, limpiando...", e);
        localStorage.removeItem('user_data');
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
        const t = state.token || localStorage.getItem('admin_token');
        return !!t;
    },

    get isAdmin() {
        return state.user?.esAdmin === true || state.user?.esAdmin === 'true';
    },


    get isProfileComplete() {

        return state.user?.perfilCompleto === true;
    },

    setUser(userData) {

        state.user = userData;
        if (userData.token) {
            state.token = userData.token;
            localStorage.setItem('admin_token', userData.token);
        }
        localStorage.setItem('user_data', JSON.stringify(userData));
    },


    setProfileComplete(status) {
        if (state.user) {
            state.user.perfilCompleto = status;
            localStorage.setItem('user_data', JSON.stringify(state.user));
        }
    },

    clearUser() {
        state.user = null;
        state.token = null;
        localStorage.removeItem('admin_token');
        localStorage.removeItem('user_data');
    },

    hasRole(role) {
        if (role === 'ADMIN') return this.isAdmin;
        return false;
    }
});