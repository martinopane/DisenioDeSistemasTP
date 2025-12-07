import axios from 'axios';
import { getUser } from '../auth/authService';

const config = window.config || {};
// Apunta al puerto 8081
const adminApiUrl = config.ADMIN_API_URL || "http://localhost:8081";

const axiosAdmin = axios.create({
    baseURL: adminApiUrl,
    headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
    }
});

axiosAdmin.interceptors.request.use(async (config) => {
    try {
        const user = await getUser();
        if (user && user.access_token) {
            config.headers.Authorization = `Bearer ${user.access_token}`;
        }
    } catch (error) {
        console.error("Error token admin:", error);
    }
    return config;
}, error => Promise.reject(error));

export default axiosAdmin;