import axios from 'axios';


const adminUrl = "http://localhost:8081";

const axiosAdmin = axios.create({
    baseURL: adminUrl,
    headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
    }
});

axiosAdmin.interceptors.request.use((config) => {
    const token = localStorage.getItem('admin_token');
    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

export default axiosAdmin;