import axios from 'axios';
import { getUser } from '../auth/authService';

const statisticsApiUrl = window.config.STATISTICS_API_URL;

const apiClient = axios.create({
    baseURL: statisticsApiUrl
});

export default apiClient;