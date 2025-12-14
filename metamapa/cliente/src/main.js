import { createApp } from 'vue';
import App from './App.vue';
import router from './router';
import { getUser, login } from './auth/authService';
import './style.css';

const app = createApp(App);


// Montar App
app.use(router);
app.mount('#app');
