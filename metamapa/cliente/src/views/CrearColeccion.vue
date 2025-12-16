<template>
  <div class="min-h-screen bg-slate-900 py-10 px-4 sm:px-6 lg:px-8 relative">
    <div class="max-w-4xl mx-auto">

      <div class="mb-8 border-b border-slate-700 pb-4">
        <h1 class="text-3xl font-bold text-indigo-400">Nueva Colección</h1>
        <p class="mt-1 text-slate-400 text-sm">Configura los parámetros para agrupar y consensuar hechos.</p>
      </div>

      <div class="bg-slate-800 rounded-xl shadow-lg border border-slate-700 overflow-hidden">
        <form @submit.prevent="crearColeccion" class="p-8 space-y-8">

          <div class="grid grid-cols-1 gap-y-6 gap-x-4 sm:grid-cols-6">
            <div class="sm:col-span-4">
              <label class="block text-sm font-bold text-slate-200 mb-1">Título</label>
              <input v-model="form.titulo" type="text" required
                     class="block w-full rounded-lg border-slate-600 bg-slate-700 text-white placeholder-slate-400 focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-4 py-2 border transition-colors"
                     placeholder="Ej: Incendios Córdoba 2025" />
            </div>

            <div class="sm:col-span-2">
              <label class="block text-sm font-bold text-slate-200 mb-1">Algoritmo de Consenso</label>
              <select v-model="form.consenso"
                      class="block w-full rounded-lg border-slate-600 bg-slate-700 text-white focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-3 py-2 border">
                <option value="MAYORIA_SIMPLE">Mayoría Simple</option>
                <option value="ABSOLUTO">Absoluto (Unanimidad)</option>
                <option value="MULTIPLES_MENCIONES">Múltiples Menciones</option>
              </select>
            </div>

            <div class="sm:col-span-6">
              <label class="block text-sm font-bold text-slate-200 mb-1">Descripción</label>
              <textarea v-model="form.descripcion" rows="3"
                        class="block w-full rounded-lg border-slate-600 bg-slate-700 text-white placeholder-slate-400 focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-4 py-2 border transition-colors resize-none"
                        placeholder="Describe el propósito de esta colección...">
              </textarea>
            </div>
          </div>

          <hr class="border-slate-700" />

          <div>
            <h3 class="text-lg font-bold leading-6 text-indigo-400 mb-4 flex items-center gap-2">
              <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
              </svg>
              Fuentes de Datos
            </h3>

            <div class="bg-slate-900/50 rounded-lg p-5 border border-slate-700">
              <div class="grid grid-cols-1 md:grid-cols-2 gap-6">

                <div v-if="datasets.length">
                  <p class="text-xs font-bold text-slate-400 uppercase tracking-wider mb-3">Datasets Estáticos</p>
                  <div class="space-y-2">
                    <label v-for="file in datasets" :key="file" class="flex items-center p-2 rounded hover:bg-slate-800 transition-all cursor-pointer border border-transparent hover:border-slate-600">
                      <input type="checkbox" :value="{ tipo: 'estatica', url: file }" v-model="fuentesSeleccionadas"
                             class="h-5 w-5 text-indigo-500 border-slate-600 rounded focus:ring-indigo-500 bg-slate-700" />
                      <span class="ml-3 text-sm text-slate-300 font-medium truncate" :title="file">{{ file }}</span>
                    </label>
                  </div>
                </div>

                <div class="space-y-6">
                  <div v-if="proxies.length">
                    <p class="text-xs font-bold text-slate-400 uppercase tracking-wider mb-3">Fuentes Proxy</p>
                    <div class="space-y-2">
                      <label v-for="px in proxies" :key="px" class="flex items-center p-2 rounded hover:bg-slate-800 transition-all cursor-pointer border border-transparent hover:border-slate-600">
                        <input type="checkbox" :value="{ tipo: 'proxy', url: px }" v-model="fuentesSeleccionadas"
                               class="h-5 w-5 text-indigo-500 border-slate-600 rounded focus:ring-indigo-500 bg-slate-700" />
                        <span class="ml-3 text-sm text-slate-300 font-medium truncate">{{ px }}</span>
                      </label>
                    </div>
                  </div>

                  <div>
                    <p class="text-xs font-bold text-slate-400 uppercase tracking-wider mb-3">Fuentes Dinámicas</p>
                    <label class="flex items-center p-2 rounded hover:bg-slate-800 transition-all cursor-pointer border border-transparent hover:border-slate-600">
                      <input type="checkbox" :value="{ tipo: 'dinamica', url: 'crowdsourcing' }" v-model="fuentesSeleccionadas"
                             class="h-5 w-5 text-indigo-500 border-slate-600 rounded focus:ring-indigo-500 bg-slate-700" />
                      <span class="ml-3 text-sm text-slate-300 font-bold">Reportes de Usuarios (Crowdsourcing)</span>
                    </label>
                  </div>
                </div>

              </div>
            </div>
          </div>

          <hr class="border-slate-700" />

          <div>
            <div class="flex justify-between items-center mb-4">
              <h3 class="text-lg font-bold leading-6 text-indigo-400 flex items-center gap-2">
                <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 4a1 1 0 011-1h16a1 1 0 011 1v2.586a1 1 0 01-.293.707l-6.414 6.414a1 1 0 00-.293.707V17l-4 4v-6.586a1 1 0 00-.293-.707L3.293 7.293A1 1 0 013 6.586V4z" />
                </svg>
                Criterios de Pertenencia
              </h3>
              <button type="button" @click="mostrarModal = true"
                      class="inline-flex items-center px-4 py-2 border border-transparent text-sm font-bold rounded-md text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none shadow-lg transition-colors">
                + Agregar criterio
              </button>
            </div>

            <div class="bg-slate-900/50 rounded-lg p-5 border border-slate-700 min-h-[100px]">

              <div v-if="criteriosAgregados.length" class="space-y-3">
                <div v-for="(c, i) in criteriosAgregados" :key="i"
                     class="bg-slate-800 p-3 rounded-lg border border-slate-600 shadow-sm flex justify-between items-center group hover:border-indigo-500 transition-colors">

                  <div class="flex items-center gap-3">
                    <span class="inline-flex items-center px-3 py-1 rounded-full text-xs font-bold bg-indigo-900/50 text-indigo-300 border border-indigo-700">
                      {{ c.tipo }}
                    </span>
                    <p class="text-sm text-slate-300 font-medium">{{ resumirCriterio(c) }}</p>
                  </div>

                  <button type="button" @click="criteriosAgregados.splice(i, 1)"
                          class="text-slate-500 hover:text-red-400 transition-colors p-1 rounded-full hover:bg-red-900/20">
                    <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
                    </svg>
                  </button>
                </div>
              </div>

              <div v-else class="flex flex-col items-center justify-center py-6 text-center">
                <p class="text-sm text-slate-500 italic">No has definido criterios. Se aceptarán todos los hechos disponibles.</p>
              </div>
            </div>
          </div>

          <div class="pt-6 border-t border-slate-700 flex justify-end gap-3">
            <button type="button" @click="$router.back()"
                    class="px-5 py-2.5 rounded-lg text-sm font-bold text-slate-300 bg-slate-700 border border-slate-600 hover:bg-slate-600 transition-colors">
              Cancelar
            </button>
            <button type="submit" :disabled="loading || fuentesSeleccionadas.length === 0"
                    class="px-5 py-2.5 rounded-lg text-sm font-bold text-white bg-indigo-600 hover:bg-indigo-700 shadow-lg hover:shadow-indigo-500/30 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 disabled:opacity-50 disabled:cursor-not-allowed transition-all">
              {{ loading ? 'Creando...' : 'Crear Colección' }}
            </button>
          </div>

        </form>
      </div>
    </div>

    <transition
        enter-active-class="transform ease-out duration-300 transition"
        enter-from-class="translate-y-2 opacity-0 sm:translate-y-0 sm:translate-x-2"
        enter-to-class="translate-y-0 opacity-100 sm:translate-x-0"
        leave-active-class="transition ease-in duration-100"
        leave-from-class="opacity-100"
        leave-to-class="opacity-0"
    >
      <div v-if="showToast" class="fixed bottom-5 right-5 z-50 max-w-sm w-full bg-slate-800 border-l-4 border-green-500 rounded-lg shadow-2xl p-4 flex items-start gap-4">
        <div class="flex-shrink-0">
          <svg class="h-6 w-6 text-green-500" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
        </div>
        <div class="flex-1">
          <h3 class="text-sm font-bold text-white">¡Éxito!</h3>
          <p class="mt-1 text-sm text-slate-300">La colección se ha creado correctamente.</p>
        </div>
      </div>
    </transition>


    <div v-if="mostrarModal" class="fixed inset-0 z-50 overflow-y-auto" aria-labelledby="modal-title" role="dialog" aria-modal="true">
      <div class="fixed inset-0 bg-black/80 backdrop-blur-sm transition-opacity" @click="cancelarCriterio"></div>

      <div class="flex items-center justify-center min-h-screen p-4 text-center sm:p-0">
        <div class="relative bg-slate-800 rounded-lg text-left overflow-hidden shadow-2xl transform transition-all sm:my-8 sm:max-w-lg w-full border border-slate-700">

          <div class="px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
            <div class="sm:flex sm:items-start">
              <div class="mx-auto flex-shrink-0 flex items-center justify-center h-12 w-12 rounded-full bg-indigo-900/50 sm:mx-0 sm:h-10 sm:w-10">
                <svg class="h-6 w-6 text-indigo-400" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4" />
                </svg>
              </div>
              <div class="mt-3 text-center sm:mt-0 sm:ml-4 sm:text-left w-full">
                <h3 class="text-lg leading-6 font-bold text-white" id="modal-title">Agregar Nuevo Criterio</h3>
                <div class="mt-4 space-y-4">

                  <div>
                    <label class="block text-xs font-bold text-slate-400 uppercase tracking-wider mb-1">Tipo de Criterio</label>
                    <select v-model="criterioActual.tipo" class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm py-2 px-3 border">
                      <option disabled value="">Seleccionar...</option>
                      <option value="Categoria">Categoría</option>
                      <option value="FechaCarga">Fecha de carga</option>
                      <option value="FechaHecho">Fecha del hecho</option>
                      <option value="TituloContiene">Título contiene</option>
                      <option value="Origen">Origen</option>
                      <option value="Ubicacion">Ubicación</option>
                    </select>
                  </div>

                  <div v-if="criterioActual.tipo" class="bg-slate-900/50 p-4 rounded-md border border-slate-700">

                    <div v-if="criterioActual.tipo === 'Categoria'">
                      <label class="block text-sm font-bold text-slate-200 mb-1">Nombre de la Categoría</label>
                      <input v-model="criterioActual.categoria" type="text" class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-3 py-2 border placeholder-slate-400" placeholder="Ej: Incendios" />
                    </div>

                    <div v-if="['FechaCarga', 'FechaHecho'].includes(criterioActual.tipo)" class="grid grid-cols-2 gap-3">
                      <div>
                        <label class="block text-sm font-bold text-slate-200 mb-1">Desde</label>
                        <input v-model="criterioActual.inicio" type="date" class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-2 py-1 border" />
                      </div>
                      <div>
                        <label class="block text-sm font-bold text-slate-200 mb-1">Hasta</label>
                        <input v-model="criterioActual.fin" type="date" class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-2 py-1 border" />
                      </div>
                    </div>

                    <div v-if="criterioActual.tipo === 'TituloContiene'">
                      <label class="block text-sm font-bold text-slate-200 mb-1">Texto a buscar</label>
                      <input v-model="criterioActual.texto" type="text" class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-3 py-2 border placeholder-slate-400" />
                    </div>

                    <div v-if="criterioActual.tipo === 'Origen'" class="space-y-2">
                      <label class="block text-sm font-bold text-slate-200 mb-1">Seleccionar Origen(es)</label>
                      <div class="flex flex-col gap-2">
                        <label class="inline-flex items-center">
                          <input type="checkbox" value="manual" v-model="criterioActual.origen" class="rounded border-slate-600 bg-slate-700 text-indigo-500 shadow-sm focus:ring-indigo-500 h-4 w-4">
                          <span class="ml-2 text-sm text-slate-300">Carga Manual</span>
                        </label>
                        <label class="inline-flex items-center">
                          <input type="checkbox" value="dataset" v-model="criterioActual.origen" class="rounded border-slate-600 bg-slate-700 text-indigo-500 shadow-sm focus:ring-indigo-500 h-4 w-4">
                          <span class="ml-2 text-sm text-slate-300">Dataset</span>
                        </label>
                        <label class="inline-flex items-center">
                          <input type="checkbox" value="contribuyente" v-model="criterioActual.origen" class="rounded border-slate-600 bg-slate-700 text-indigo-500 shadow-sm focus:ring-indigo-500 h-4 w-4">
                          <span class="ml-2 text-sm text-slate-300">Contribuyente</span>
                        </label>
                      </div>
                    </div>

                    <div v-if="criterioActual.tipo === 'Ubicacion'" class="space-y-3">
                      <div>
                        <label class="block text-sm font-bold text-slate-200 mb-1">Nivel de detalle</label>
                        <select v-model="criterioActual.nivel" class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm py-2 px-3 border">
                          <option value="PAIS">Solo País</option>
                          <option value="PROVINCIA">País + Provincia</option>
                          <option value="LOCALIDAD">País + Provincia + Localidad</option>
                        </select>
                      </div>

                      <div>
                        <label class="block text-sm font-bold text-slate-200 mb-1">Buscar lugar</label>
                        <div class="relative">
                          <input v-model="ubicacionBusqueda" @input="buscarUbicacion" type="text"
                                 placeholder="Ej: Córdoba, Argentina"
                                 class="block w-full rounded-md border-slate-600 bg-slate-700 text-white shadow-sm focus:border-indigo-500 focus:ring-indigo-500 sm:text-sm px-3 py-2 border placeholder-slate-400" />

                          <ul v-if="ubicacionResultados.length" class="absolute z-10 w-full bg-slate-700 border border-slate-600 mt-1 rounded-md shadow-xl max-h-40 overflow-y-auto">
                            <li v-for="(r, i) in ubicacionResultados" :key="i" @click="seleccionarUbicacion(r)"
                                class="px-3 py-2 hover:bg-slate-600 cursor-pointer text-sm text-slate-200 border-b last:border-0 border-slate-600">
                              {{ r.display_name }}
                            </li>
                          </ul>
                        </div>
                      </div>

                      <div class="bg-slate-800 p-2 rounded border border-slate-600 text-xs text-slate-400">
                        <p><strong class="text-slate-300">Seleccionado:</strong></p>
                        <p>País: {{ criterioActual.pais || '-' }}</p>
                        <p>Provincia: {{ criterioActual.provincia || '-' }}</p>
                        <p>Localidad: {{ criterioActual.localidad || '-' }}</p>
                      </div>
                    </div>

                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="bg-slate-800 px-4 py-3 sm:px-6 sm:flex sm:flex-row-reverse border-t border-slate-700">
            <button type="button" @click="confirmarCriterio"
                    class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-indigo-600 text-base font-bold text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 sm:ml-3 sm:w-auto sm:text-sm">
              Agregar
            </button>
            <button type="button" @click="cancelarCriterio"
                    class="mt-3 w-full inline-flex justify-center rounded-md border border-slate-600 shadow-sm px-4 py-2 bg-slate-700 text-base font-bold text-slate-300 hover:bg-slate-600 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-slate-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-sm">
              Cancelar
            </button>
          </div>
        </div>
      </div>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { userStore } from '../stores/userStore'
import { useRouter } from 'vue-router'
import apiClient from '../api/clientEstatica'

const router = useRouter()

const loading = ref(false)
const mostrarModal = ref(false)
const showToast = ref(false)

const criteriosAgregados = ref([])

const criterioActual = ref({
  tipo: "",
  categoria: "",
  inicio: "",
  fin: "",
  texto: "",
  origen: [],
  nivel: "LOCALIDAD",
  pais: "",
  provincia: "",
  localidad: ""
})

const cancelarCriterio = () => {
  mostrarModal.value = false
  criterioActual.value = {
    tipo: "",
    categoria: "",
    inicio: "",
    fin: "",
    texto: "",
    origen: [],
    pais: "",
    provincia: "",
    localidad: ""
  }
}

const confirmarCriterio = () => {
  if (!criterioActual.value.tipo) return

  if (criterioActual.value.tipo === "Ubicacion") {

    if (criterioActual.value.nivel === "PAIS") {
      criterioActual.value.provincia = ""
      criterioActual.value.localidad = ""
    }

    if (criterioActual.value.nivel === "PROVINCIA") {
      criterioActual.value.localidad = ""
    }
  }

  criteriosAgregados.value.push(JSON.parse(JSON.stringify(criterioActual.value)))
  cancelarCriterio()
}


const resumirCriterio = (c) => {
  switch (c.tipo) {
    case "Categoria":
      return `Categoría = "${c.categoria}"`
    case "FechaCarga":
      return `Carga: ${c.inicio} → ${c.fin}`
    case "FechaHecho":
      return `Hecho: ${c.inicio} → ${c.fin}`
    case "TituloContiene":
      return `Título contiene "${c.texto}"`
    case "Origen":
      return `Origen: ${c.origen.join(', ')}`
    case "Ubicacion":
      return `${c.pais}, ${c.provincia}, ${c.localidad}`
  }
}


const datasets = ref([])
const proxies = ref([])
const fuentesSeleccionadas = ref([])


const form = ref({
  titulo: '',
  descripcion: '',
  consenso: 'ConsensoMayoriaSimple'
})

// Cargar datos iniciales
onMounted(async () => {
  if (!userStore.isAuthenticated || !userStore.isAdmin) {
    router.push('/')
    return
  }

  datasets.value = (await apiClient.get('datasets/')).data

  proxies.value = [
    "https://api.ong1.org/hechos",
    "https://metamapa.otra.org/api/hechos"
  ]
})

const ubicacionBusqueda = ref("")
const ubicacionResultados = ref([])

const buscarUbicacion = async () => {
  if (ubicacionBusqueda.value.length < 3) {
    ubicacionResultados.value = []
    return
  }

  const res = await axios.get(
      `https://nominatim.openstreetmap.org/search`,
      {
        params: {
          q: ubicacionBusqueda.value,
          format: "json",
          addressdetails: 1,
          limit: 5
        }
      }
  )

  ubicacionResultados.value = res.data
}

const seleccionarUbicacion = (item) => {
  const addr = item.address || {}

  criterioActual.value.pais = addr.country || ""
  criterioActual.value.provincia = addr.state || addr.region || ""
  criterioActual.value.localidad =
      addr.city || addr.town || addr.village || addr.municipality || ""

  ubicacionResultados.value = []
  ubicacionBusqueda.value = item.display_name
}


const mapearCriteriosParaBackend = () => {
  const result = []

  criteriosAgregados.value.forEach(c => {
    const tipo = c.tipo.toLowerCase()

    switch (tipo) {

      case "categoria":
        result.push({
          tipo: "categoria",
          categoria: c.categoria
        })
        break


      case "fechahecho":
        result.push({
          tipo: "fechahecho",
          fechaDesde: c.inicio,
          fechaHasta: c.fin
        })
        break

      case "fechacarga":
        result.push({
          tipo: "fechacarga",
          fechaDesde: c.inicio,
          fechaHasta: c.fin
        })
        break


      case "origen":
        c.origen.forEach(o => {
          result.push({
            tipo: "origen",
            origen: o
          })
        })
        break


      case "ubicacion":
        result.push({
          tipo: "ubicacion",
          nivel: c.nivel,
          pais: c.pais,
          provincia: c.provincia || null,
          localidad: c.localidad || null
        })
        break
    }
  })

  return result
}


const crearColeccion = async () => {
  if (fuentesSeleccionadas.value.length === 0) {
    alert("Debes seleccionar al menos una fuente de datos.");
    return;
  }
  loading.value = true

  const payload = {
    ...form.value,
    fuentes: fuentesSeleccionadas.value,
    criterios: mapearCriteriosParaBackend()
  }

  const adminUrl = window.config.AGREGADOR_ADMIN_API_URL;

  try {
    await axios.post(`${adminUrl}/admin/colecciones`, payload, {
      headers: {
        Authorization: "Bearer " + userStore.token
      }
    })


    showToast.value = true
    setTimeout(() => {
      showToast.value = false
      router.push("/colecciones")
    }, 2000)

  } catch (err) {
    console.error(err)
    alert("Error al crear la colección")
  } finally {
    loading.value = false
  }
}
</script>