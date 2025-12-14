<template>
    <form @submit.prevent="submit">
        <input type="file" @change="handleFileUpload">

        </input>
        <button type="submit">
            Cargar
        </button>
    </form>
</template>

<script setup>
import { reactive } from 'vue';
import apiClient from '../api/clientEstatica';

    const form = reactive({
        archivos: []
    });

    const handleFileUpload = (event) => {
        form.archivos = Array.from(event.target.files);
    };
    const submit = async () => {
        try{
            const formData = new FormData();
            form.archivos.forEach(file => {
                formData.append('archivos', file);
            });
            await apiClient.post('/datasets', formData);
        }
        catch (error){
            console.log("Error: " + error);
        }
    }
</script>