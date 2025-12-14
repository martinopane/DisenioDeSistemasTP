import axios from 'axios';


const config = window.config || {};
const apiUrl = /*hay que poner una var global para la de estadisticas*/ "https://cargador_estatico_1-dev.metamapa.com/";

const apiClient = axios.create({
    baseURL: apiUrl
});


export default apiClient;