<template>
  <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
    <h2 class="text-2xl font-bold mb-6">Gestión de Solicitudes de Eliminación</h2>

    <div class="bg-white shadow overflow-hidden sm:rounded-lg">
      <table class="min-w-full divide-y divide-gray-200">
        <thead class="bg-gray-50">
        <tr>
          <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">ID</th>
          <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Motivo</th>
          <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Estado</th>
          <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Acciones</th>
        </tr>
        </thead>
        <tbody class="bg-white divide-y divide-gray-200">
        <tr v-for="solicitud in solicitudes" :key="solicitud.id">
          <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-900">{{ solicitud.id }}</td>

          <td class="px-6 py-4 text-sm text-gray-500">{{ solicitud.descripcion }}</td>

          <td class="px-6 py-4 whitespace-nowrap">
              <span :class="claseEstado(solicitud.estado)" class="px-2 inline-flex text-xs leading-5 font-semibold rounded-full">
                {{ solicitud.estado }}
              </span>
          </td>

          <td class="px-6 py-4 whitespace-nowrap text-sm font-medium">
            <div v-if="solicitud.estado === 'PENDIENTE'">
              <button @click="procesar(solicitud.id, 'aprobar')" class="text-green-600 hover:text-green-900 mr-4 font-bold">Aceptar</button>
              <button @click="procesar(solicitud.id, 'rechazar')" class="text-red-600 hover:text-red-900 font-bold">Rechazar</button>
            </div>
            <span v-else class="text-gray-400">Procesada</span>
          </td>
        </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      solicitudes: [],
      adminId: 1 // ID hardcodeado para pruebas
    }
  },
  mounted() {
    this.fetchSolicitudes();
  },
  methods: {
    async fetchSolicitudes() {
      try {
        const response = await fetch('http://localhost:8081/admin/solicitudes');
        this.solicitudes = await response.json();
        console.log("Solicitudes cargadas:", this.solicitudes);
      } catch (error) {
        console.error("Error cargando solicitudes:", error);
      }
    },
    async procesar(id, accion) {
      if(!confirm(`¿Estás seguro de ${accion} esta solicitud?`)) return;

      try {
        const response = await fetch(`http://localhost:8081/admin/solicitudes/${id}/${accion}`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ id_admin: this.adminId })
        });

        if (response.ok) {
          this.fetchSolicitudes();
        } else {
          alert("Error procesando solicitud");
        }
      } catch (error) {
        console.error(error);
      }
    },
    claseEstado(estado) {
      // AHORA COINCIDE CON EL BACKEND (MAYÚSCULAS)
      if (estado === 'ACEPTADO') return 'bg-green-100 text-green-800';
      if (estado === 'RECHAZADO') return 'bg-red-100 text-red-800';
      return 'bg-yellow-100 text-yellow-800';
    }
  }
}
</script>