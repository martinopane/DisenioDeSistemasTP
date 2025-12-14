import axios from 'axios';
import router from '../router';
import { userStore } from '../stores/userStore';

const config = window.config || {};
const apiUrl = config.API_URL || "http://localhost:8080";

const axiosClient = axios.create({
    baseURL: apiUrl + '/api',
    headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
    }
});

axiosClient.interceptors.request.use((config) => {
    let token = userStore.token;

    if (!token) {
        token = localStorage.getItem('admin_token');
    }

    console.log(`🚀 [API Request] ${config.method.toUpperCase()} ${config.url} | Token: ${token ? 'SI' : 'NO'}`);

    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
}, (error) => Promise.reject(error));


axiosClient.interceptors.response.use(
    response => response,
    error => {
        if (error.response && error.response.status === 401) {
            console.warn("⛔ [Axios] Error 401: Token rechazado por el Backend.");

            console.error("⚠️ El backend rechazó tu credencial. Revisa la solapa Network/Red.");
        }
        return Promise.reject(error);
    }
);

export default axiosClient;