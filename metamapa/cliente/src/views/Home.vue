<template>
  <div class="relative flex-grow flex items-center justify-center overflow-hidden min-h-[calc(100vh-85px)]">

    <img
        src="https://static.vecteezy.com/system/resources/previews/026/843/330/non_2x/world-map-isolated-on-white-background-flat-earth-gray-map-template-for-web-site-pattern-anual-report-inphographics-globe-similar-worldmap-icon-travel-worldwide-map-silhouette-backdrop-free-vector.jpg"
        alt="Fondo de mapa global"
        class="absolute inset-0 w-full h-full object-cover z-0 opacity-40"
    />

    <div class="absolute inset-0 bg-slate-900 bg-opacity-80 z-10"></div>

    <div class="relative z-20 text-center px-4 animate-fade-in-up">
      <h1 class="text-6xl md:text-8xl font-extrabold tracking-tight text-white drop-shadow-2xl mb-4">
        METAMAPA
      </h1>
      <p class="text-xl md:text-2xl text-indigo-200 font-light tracking-wide mb-10">
        Tu explorador de hechos globales
      </p>

      <div class="flex flex-col sm:flex-row justify-center gap-4">
        <router-link to="/mapa" class="bg-indigo-600 hover:bg-indigo-700 text-white text-lg font-semibold py-3 px-8 rounded-full shadow-lg transition transform hover:scale-105">
          Ver Mapa
        </router-link>
        <router-link to="/colecciones" class="bg-slate-700 hover:bg-slate-600 text-white text-lg font-semibold py-3 px-8 rounded-full shadow-lg transition transform hover:scale-105 border border-slate-600">
          Explorar Colecciones
        </router-link>
      </div>
    </div>
  </div>
</template>

<style scoped>
@keyframes fadeInUp {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}
.animate-fade-in-up {
  animation: fadeInUp 0.8s ease-out forwards;
}
</style>