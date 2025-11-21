import axios from 'axios';
import authService from '../auth/authService';

// Usar la variable inyectada por el entrypoint.sh
const baseURL = (window.config && window.config.API_URL)
    ? window.config.API_URL
    : 'http://localhost:8080/api';

const apiClient = axios.create({
    baseURL: baseURL,
    headers: { 'Content-Type': 'application/json' },
});

apiClient.interceptors.request.use(async (config) => {
    const loggedIn = await authService.isLoggedIn();
    if (loggedIn) {
        const token = await authService.getToken();
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
    }
    return config;
}, (error) => Promise.reject(error));

export default apiClient;