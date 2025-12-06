import { reactive } from 'vue';
import axiosClient from '../api/axiosClient';

export const userStore = reactive({
    // Estado inicial
    user: null,
    isAuthenticated: false,
    roles: [],
    permissions: [],

    // Acción para cargar el perfil desde el Backend
    async fetchProfile() {
        try {
            const { data } = await axiosClient.get('/api/me');

            this.user = data;
            this.roles = data.roles || [];
            this.permissions = data.permissions || [];
            this.isAuthenticated = true;

            console.log('👤 Perfil cargado:', this.user.username);
        } catch (error) {
            console.error('Error cargando perfil:', error);
            this.isAuthenticated = false;
            this.user = null;
        }
    },

    // Helpers para verificar permisos en la UI
    hasRole(roleName) {
        return this.roles.includes(roleName);
    },

    can(permissionName) {
        // Si es ADMIN (legacy o rol), puede todo
        if (this.hasRole('ADMIN')) return true;
        return this.permissions.includes(permissionName);
    },

    logout() {
        this.user = null;
        this.isAuthenticated = false;
        this.roles = [];
        this.permissions = [];
    }
});