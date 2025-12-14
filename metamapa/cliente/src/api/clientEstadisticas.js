import axios from 'axios';
import { getUser } from '../auth/authService';


const config = window.config || {};
const apiUrl = /*hay que poner una var global para la de estadisticas*/ "https://estadisticas-dev.metamapa.com";

const apiClient = axios.create({
    baseURL: apiUrl
});


export default apiClient;