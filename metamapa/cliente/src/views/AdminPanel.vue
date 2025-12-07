<template>
  <div class="min-h-screen bg-slate-900 text-white p-6">
    <div class="max-w-7xl mx-auto">

      <div class="md:flex md:items-center md:justify-between mb-10 border-b border-slate-700 pb-6">
        <div class="flex-1 min-w-0">
          <h2 class="text-3xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-indigo-400 to-cyan-400 tracking-tight">
            Panel de Administración
          </h2>
          <p class="text-sm text-slate-400 mt-2">Gestión integral y moderación de Metamapa</p>
        </div>
      </div>

      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 mb-12">

        <router-link to="/admin/revision-hechos"
                     class="block group bg-slate-800 overflow-hidden rounded-xl border border-slate-700 hover:border-indigo-500/50 hover:shadow-2xl hover:shadow-indigo-500/10 transition-all duration-300 transform hover:-translate-y-1 relative">

          <div class="absolute left-0 top-0 bottom-0 w-1 bg-indigo-500 transition-all group-hover:w-2"></div>

          <div class="px-6 py-6 pl-8">
            <div class="flex items-center justify-between mb-4">
              <span class="p-3 rounded-lg bg-indigo-500/10 text-indigo-400 group-hover:bg-indigo-500 group-hover:text-white transition-colors">
                🔍
              </span>
              <span class="text-[10px] font-bold px-2 py-1 bg-indigo-500/20 text-indigo-300 rounded-full border border-indigo-500/30">
                Prioridad
              </span>
            </div>
            <dt class="text-lg font-bold text-white group-hover:text-indigo-300 transition-colors">Revisión de Hechos</dt>
            <dd class="mt-2 text-sm text-slate-400">
              Modera los reportes pendientes de aprobación o rechazo.
            </dd>
          </div>
        </router-link>

        <router-link to="/admin/solicitudes-view"
                     class="block group bg-slate-800 overflow-hidden rounded-xl border border-slate-700 hover:border-red-500/50 hover:shadow-2xl hover:shadow-red-500/10 transition-all duration-300 transform hover:-translate-y-1 relative">

          <div class="absolute left-0 top-0 bottom-0 w-1 bg-red-500 transition-all group-hover:w-2"></div>

          <div class="px-6 py-6 pl-8">
            <div class="flex items-center justify-between mb-4">
              <span class="p-3 rounded-lg bg-red-500/10 text-red-400 group-hover:bg-red-500 group-hover:text-white transition-colors">
                🗑️
              </span>
            </div>
            <dt class="text-lg font-bold text-white group-hover:text-red-300 transition-colors">Solicitudes de Baja</dt>
            <dd class="mt-2 text-sm text-slate-400">
              Gestiona las peticiones de eliminación de contenido.
            </dd>
          </div>
        </router-link>

        <router-link to="/admin/crear-coleccion"
                     class="block group bg-slate-800 overflow-hidden rounded-xl border border-slate-700 hover:border-emerald-500/50 hover:shadow-2xl hover:shadow-emerald-500/10 transition-all duration-300 transform hover:-translate-y-1 relative">

          <div class="absolute left-0 top-0 bottom-0 w-1 bg-emerald-500 transition-all group-hover:w-2"></div>

          <div class="px-6 py-6 pl-8">
            <div class="flex items-center justify-between mb-4">
              <span class="p-3 rounded-lg bg-emerald-500/10 text-emerald-400 group-hover:bg-emerald-500 group-hover:text-white transition-colors">
                📂
              </span>
            </div>
            <dt class="text-lg font-bold text-white group-hover:text-emerald-300 transition-colors">Nueva Colección</dt>
            <dd class="mt-2 text-sm text-slate-400">
              Crea agrupaciones de hechos curadas para los usuarios.
            </dd>
          </div>
        </router-link>

      </div>

      <h3 class="text-lg leading-6 font-bold text-slate-200 mb-4 border-l-4 border-slate-600 pl-3">Configuraciones Generales</h3>
      <div class="bg-slate-800 shadow-xl overflow-hidden sm:rounded-xl border border-slate-700">
        <ul class="divide-y divide-slate-700">
          <li class="px-6 py-5 hover:bg-slate-700/50 transition-colors cursor-pointer group">
            <div class="flex items-center justify-between">
              <div class="flex items-center gap-4">
                <span class="p-2 bg-slate-900 rounded-lg text-slate-400 group-hover:text-white transition-colors">👤</span>
                <div>
                  <p class="text-sm font-medium text-indigo-400 group-hover:text-indigo-300 truncate transition-colors">Gestión de Usuarios</p>
                  <p class="text-xs text-slate-500 group-hover:text-slate-400 transition-colors">Roles, permisos y bloqueos</p>
                </div>
              </div>
              <div class="flex items-center">
                <p class="px-2 py-1 inline-flex text-xs leading-5 font-semibold rounded-md bg-emerald-500/10 text-emerald-400 border border-emerald-500/20">
                  Sistema Activo
                </p>
                <svg class="h-5 w-5 text-slate-500 ml-4 group-hover:text-white transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
                </svg>
              </div>
            </div>
          </li>

        </ul>
      </div>

    </div>
  </div>
</template>