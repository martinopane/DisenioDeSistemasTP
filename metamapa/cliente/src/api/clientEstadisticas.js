import axios from 'axios';
import { getUser } from '../auth/authService';

// Detectar configuración global (igual que en authService) o usar localhost por defecto
const config = window.config || {};
const apiUrl = /*hay que poner una var global para la de estadisticas*/ "https://estadisticas-dev.metamapa.com";

const apiClient = axios.create({
    baseURL: apiUrl
});


export default apiClient;