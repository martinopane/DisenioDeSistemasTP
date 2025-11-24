import axios from 'axios';
import { getUser } from '../auth/authService';

const apiClient = axios.create({

    baseURL: 'https://agregador-dev.metamapa.com',
    // ----------------------------------------------------------------------------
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