import axios from 'axios';

const staticApiUrl = window.config.STATIC_API_URL;

const apiClient = axios.create({
    baseURL: staticApiUrl
});

export default apiClient;