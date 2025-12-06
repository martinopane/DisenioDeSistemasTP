import axios from 'axios';
import { getUser } from '../auth/authService';

// Detectar configuración global (igual que en authService) o usar localhost por defecto
const config = window.config || {};
const apiUrl = config.API_URL || "http://localhost:8080";

const apiClient = axios.create({
    baseURL: apiUrl,
    headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
    }
});

apiClient.interceptors.request.use(async (config) => {
    try {
        const user = await getUser();
        if (user && user.access_token) {
            config.headers.Authorization = `Bearer ${user.access_token}`;
        }
    } catch (error) {
        console.error("Error inyectando token:", error);
    }
    return config;
}, (error) => {
    return Promise.reject(error);
});

export default apiClient;