<template>
  <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">

    <div class="md:flex md:items-center md:justify-between mb-8">
      <div class="flex-1 min-w-0">
        <h2 class="text-2xl font-bold leading-7 text-gray-900 sm:text-3xl sm:truncate">
          Panel de Administración
        </h2>
      </div>

        <div class="mt-4 flex md:mt-0 md:ml-4 space-x-3">
          <a href="/admin/solicitudes-view" class="inline-flex items-center px-4 py-2 border border-gray-300 rounded-md shadow-sm text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 focus:outline-none">
            Ver solicitudes de eliminación
          </a>
        <button class="ml-3 inline-flex items-center px-4 py-2 border border-transparent rounded-md shadow-sm text-sm font-medium text-white bg-secondary hover:bg-green-600 focus:outline-none">
          Nueva Colección
        </button>
      </div>
    </div>

    <div class="grid grid-cols-1 gap-5 sm:grid-cols-3 mb-8">
      <div class="bg-white overflow-hidden shadow rounded-lg">
        <div class="px-4 py-5 sm:p-6">
          <dt class="text-sm font-medium text-gray-500 truncate">Total Usuarios</dt>
          <dd class="mt-1 text-3xl font-semibold text-gray-900">120</dd>
        </div>
      </div>
      <div class="bg-white overflow-hidden shadow rounded-lg">
        <div class="px-4 py-5 sm:p-6">
          <dt class="text-sm font-medium text-gray-500 truncate">Colecciones Activas</dt>
          <dd class="mt-1 text-3xl font-semibold text-gray-900">15</dd>
        </div>
      </div>
      <div class="bg-white overflow-hidden shadow rounded-lg">
        <div class="px-4 py-5 sm:p-6">
          <dt class="text-sm font-medium text-gray-500 truncate">Reportes Pendientes</dt>
          <dd class="mt-1 text-3xl font-semibold text-secondary">3</dd>
        </div>
      </div>
    </div>

    <div class="bg-white shadow overflow-hidden sm:rounded-md">
      <ul class="divide-y divide-gray-200">
        <li class="px-4 py-4 sm:px-6">
          <div class="flex items-center justify-between">
            <p class="text-sm font-medium text-secondary truncate">Gestión de Usuarios</p>
            <div class="ml-2 flex-shrink-0 flex">
              <p class="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-green-100 text-green-800">Activo</p>
            </div>
          </div>
          <div class="mt-2 sm:flex sm:justify-between">
            <p class="flex items-center text-sm text-gray-500">Administrar roles y permisos</p>
          </div>
        </li>
        <li class="px-4 py-4 sm:px-6">
          <div class="flex items-center justify-between">
            <p class="text-sm font-medium text-secondary truncate">Configuración del Sistema</p>
          </div>
          <div class="mt-2 sm:flex sm:justify-between">
            <p class="flex items-center text-sm text-gray-500">Variables de entorno y conexiones</p>
          </div>
        </li>
      </ul>
    </div>

  </div>
</template>