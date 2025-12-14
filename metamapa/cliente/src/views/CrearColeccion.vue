<template>
  <div class="min-h-screen bg-gray-100 p-6">
    <div class="max-w-3xl mx-auto bg-white rounded-lg shadow-md p-8">

      <!-- ---------------------------- -->
      <!-- TÍTULO → IGUAL QUE ANTES -->
      <!-- ---------------------------- -->
      <h1 class="text-2xl font-bold text-gray-800 mb-6">Nueva Colección</h1>

      <form @submit.prevent="crearColeccion">

        <!-- Título -->
        <div class="mb-4">
          <label class="block text-gray-700 font-bold mb-2">Título</label>
          <input v-model="form.titulo" type="text" required
            class="w-full border border-gray-300 rounded px-3 py-2 focus:ring-2 focus:ring-blue-500 outline-none"
            placeholder="Ej: Incendios Córdoba 2025" />
        </div>

        <!-- Descripción -->
        <div class="mb-4">
          <label class="block text-gray-700 font-bold mb-2">Descripción</label>
          <textarea v-model="form.descripcion" rows="3"
            class="w-full border border-gray-300 rounded px-3 py-2 focus:ring-2 focus:ring-blue-500 outline-none">
          </textarea>
        </div>

        <!-- Consenso -->
        <div class="mb-6">
          <label class="block text-gray-700 font-bold mb-2">Algoritmo de Consenso</label>
          <select v-model="form.consenso" class="w-full border border-gray-300 rounded px-3 py-2 bg-white">
            <option value="MAYORIA_SIMPLE">Mayoría Simple</option>
            <option value="ABSOLUTO">Absoluto (Unanimidad)</option>
            <option value="MULTIPLES_MENCIONES">Múltiples Menciones</option>
          </select>
        </div>

        <!-- --------------------------------------- -->
        <!-- FUENTES DE DATOS: ESTÁTICAS + PROXY + DINÁMICA -->
        <!-- --------------------------------------- -->
        <div class="mb-6 p-4 bg-blue-50 rounded border border-blue-100">
          <h3 class="font-bold text-blue-800 mb-2">Fuentes de Datos</h3>

          <!-- Estáticas -->
          <div v-if="datasets.length">
            <p class="text-sm text-blue-700 font-semibold mb-1">Datasets Estáticos:</p>
            <label v-for="file in datasets" :key="file" class="flex items-center space-x-2 mb-1 cursor-pointer">
              <input type="checkbox" :value="{ tipo: 'estatica', url: file }" v-model="fuentesSeleccionadas"
                class="form-checkbox h-5 w-5 text-blue-600" />
              <span class="text-gray-700">{{ file }}</span>
            </label>

          </div>

          <!-- Proxy -->
          <div v-if="proxies.length" class="mt-3">
            <p class="text-sm text-blue-700 font-semibold mb-1">Fuentes Proxy:</p>
            <label v-for="px in proxies" :key="px" class="flex items-center space-x-2 mb-1 cursor-pointer">
              <input type="checkbox" :value="{ tipo: 'proxy', url: px }" v-model="fuentesSeleccionadas"
                class="form-checkbox h-5 w-5 text-blue-600" />
              <span class="text-gray-700">{{ px }}</span>
            </label>

          </div>

          <!-- Dinámica -->
          <div class="mt-3">
            <p class="text-sm text-blue-700 font-semibold mb-1">Fuentes Dinámicas:</p>
            <label class="flex items-center space-x-2 cursor-pointer">
              <input type="checkbox" :value="{ tipo: 'dinamica', url: 'crowdsourcing' }" v-model="fuentesSeleccionadas"
                class="form-checkbox h-5 w-5 text-blue-600" />
              <span class="text-gray-700">Reportes de Usuarios (Crowdsourcing)</span>
            </label>

          </div>
        </div>

        <!-- --------------------------------------- -->
        <!-- CRITERIOS DE PERTENENCIA -->
        <!-- --------------------------------------- -->
        <div class="mb-6 p-4 bg-green-50 rounded border border-green-100">
          <div class="flex justify-between items-center mb-3">
            <h3 class="font-bold text-green-800">Criterios de Pertenencia</h3>
            <button type="button" @click="mostrarModal = true"
              class="bg-green-600 hover:bg-green-700 text-white px-3 py-1 rounded text-sm font-bold">
              Agregar criterio
            </button>
          </div>

          <!-- Tarjetas de criterios -->
          <div v-if="criteriosAgregados.length" class="space-y-3">
            <div v-for="(c, i) in criteriosAgregados" :key="i"
              class="p-3 bg-white border border-green-300 rounded-lg flex justify-between items-center shadow-sm">

              <div>
                <p class="font-bold text-green-700">{{ c.tipo }}</p>
                <p class="text-sm text-gray-700">{{ resumirCriterio(c) }}</p>
              </div>

              <button type="button" @click="criteriosAgregados.splice(i, 1)"
                class="text-red-500 font-bold text-lg hover:text-red-700">
                ✕
              </button>
            </div>
          </div>

          <p v-else class="text-gray-500 text-sm">No hay criterios agregados.</p>
        </div>

        <!-- --------------------------------------- -->
        <!-- MODAL PARA AGREGAR CRITERIO -->
        <!-- --------------------------------------- -->
        <div v-if="mostrarModal" class="fixed inset-0 bg-black bg-opacity-40 flex items-center justify-center z-50">
          <div class="bg-white rounded-lg shadow-lg p-6 w-96">

            <h3 class="text-xl font-bold mb-4">Agregar Criterio</h3>

            <!-- Tipo -->
            <label class="block font-bold mb-1">Tipo</label>
            <select v-model="criterioActual.tipo" class="w-full border border-gray-300 rounded px-2 py-2 mb-4 bg-white">
              <option disabled value="">Elegir...</option>
              <option value="Categoria">Categoría</option>
              <option value="FechaCarga">Fecha de carga</option>
              <option value="FechaHecho">Fecha del hecho</option>
              <option value="TituloContiene">Título contiene</option>
              <option value="Origen">Origen</option>
              <option value="Ubicacion">Ubicación</option>
            </select>

            <!-- Campos dinámicos segun tipo -->

            <!-- Categoría -->
            <div v-if="criterioActual.tipo === 'Categoria'" class="mb-3">
              <label class="font-bold">Categoría</label>
              <input v-model="criterioActual.categoria" type="text" class="w-full border rounded px-2 py-1" />
            </div>

            <!-- Fecha carga -->
            <div v-if="criterioActual.tipo === 'FechaCarga'" class="grid grid-cols-2 gap-2 mb-3">
              <div>
                <label class="font-bold text-sm">Inicio</label>
                <input v-model="criterioActual.inicio" type="date" class="w-full border rounded px-1 py-1" />
              </div>
              <div>
                <label class="font-bold text-sm">Fin</label>
                <input v-model="criterioActual.fin" type="date" class="w-full border rounded px-1 py-1" />
              </div>
            </div>

            <!-- Fecha hecho -->
            <div v-if="criterioActual.tipo === 'FechaHecho'" class="grid grid-cols-2 gap-2 mb-3">
              <div>
                <label class="font-bold text-sm">Inicio</label>
                <input v-model="criterioActual.inicio" type="date" class="w-full border rounded px-1 py-1" />
              </div>
              <div>
                <label class="font-bold text-sm">Fin</label>
                <input v-model="criterioActual.fin" type="date" class="w-full border rounded px-1 py-1" />
              </div>
            </div>

            <!-- Título contiene -->
            <div v-if="criterioActual.tipo === 'TituloContiene'" class="mb-3">
              <label class="font-bold">Texto</label>
              <input v-model="criterioActual.texto" type="text" class="w-full border rounded px-2 py-1" />
            </div>

            <!-- Origen -->
            <div v-if="criterioActual.tipo === 'Origen'" class="mb-3 space-y-1">
              <label class="font-bold">Origen</label>
              <label class="flex items-center space-x-2">
                <input type="checkbox" value="manual" v-model="criterioActual.origen" /> <span>Manual</span>
              </label>
              <label class="flex items-center space-x-2">
                <input type="checkbox" value="dataset" v-model="criterioActual.origen" /> <span>Dataset</span>
              </label>
              <label class="flex items-center space-x-2">
                <input type="checkbox" value="contribuyente" v-model="criterioActual.origen" />
                <span>Contribuyente</span>
              </label>
            </div>

            <!-- Ubicación -->
            <!-- Ubicación -->
            <div v-if="criterioActual.tipo === 'Ubicacion'" class="mb-3 space-y-2">

              <!-- Nivel -->
              <label class="font-bold text-sm">Nivel de Ubicación</label>
              <select v-model="criterioActual.nivel" class="w-full border rounded px-2 py-1 bg-white">
                <option value="PAIS">Solo país</option>
                <option value="PROVINCIA">País + provincia</option>
                <option value="LOCALIDAD">País + provincia + localidad</option>
              </select>

              <!-- Buscador -->
              <label class="font-bold text-sm mt-2">Buscar ubicación</label>
              <input v-model="ubicacionBusqueda" @input="buscarUbicacion" type="text"
                placeholder="Ej: Argentina, Córdoba, Villa María" class="w-full border rounded px-2 py-1" />

              <!-- Resultados -->
              <ul v-if="ubicacionResultados.length" class="border rounded max-h-40 overflow-y-auto text-sm">
                <li v-for="(r, i) in ubicacionResultados" :key="i" @click="seleccionarUbicacion(r)"
                  class="p-2 hover:bg-gray-100 cursor-pointer">
                  {{ r.display_name }}
                </li>
              </ul>

              <!-- Resultado -->
              <div class="text-xs text-gray-600 mt-2">
                <div><strong>País:</strong> {{ criterioActual.pais || '-' }}</div>
                <div><strong>Provincia:</strong> {{ criterioActual.provincia || '-' }}</div>
                <div><strong>Localidad:</strong> {{ criterioActual.localidad || '-' }}</div>
              </div>

            </div>


            <!-- Botones -->
            <div class="flex justify-end mt-4 gap-2">
              <button type="button" @click="cancelarCriterio"
                class="px-3 py-1 text-gray-600 hover:underline">Cancelar</button>

              <button type="button" @click="confirmarCriterio"
                class="bg-green-600 hover:bg-green-700 text-white px-4 py-1 rounded font-bold">
                Agregar
              </button>
            </div>

          </div>
        </div>

        <!-- Botones -->
        <div class="flex justify-end gap-4">
          <button type="button" @click="$router.back()"
            class="text-gray-600 font-semibold hover:underline">Cancelar</button>

          <button type="submit" :disabled="loading"
            class="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-6 rounded transition disabled:opacity-50">
            {{ loading ? 'Creando...' : 'Crear Colección' }}
          </button>
        </div>

      </form>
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

// Tarjetas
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

// -------------------------------
// FUENTES
// -------------------------------
const datasets = ref([])
const proxies = ref([])
const fuentesSeleccionadas = ref([])

// -------------------------------
// FORM GENERAL
// -------------------------------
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

      /* ----------- CATEGORIA ----------- */
      case "categoria":
        result.push({
          tipo: "categoria",
          categoria: c.categoria
        })
        break

      /* ----------- FECHA HECHO ----------- */
      case "fechahecho":
        result.push({
          tipo: "fechahecho",
          fechaDesde: c.inicio,
          fechaHasta: c.fin
        })
        break

      /* ----------- FECHA CARGA ----------- */
      case "fechacarga":
        result.push({
          tipo: "fechacarga",
          fechaDesde: c.inicio,
          fechaHasta: c.fin
        })
        break

      /* ----------- ORIGEN (multiples → varios criterios) ----------- */
      case "origen":
        c.origen.forEach(o => {
          result.push({
            tipo: "origen",
            origen: o
          })
        })
        break

      /* ----------- TÍTULO Y UBICACIÓN → NO SOPORTADO POR EL BACKEND ----------- */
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

    alert("Colección creada con éxito")
    router.push("/colecciones")

  } catch (err) {
    console.error(err)
    alert("Error al crear la colección")
  } finally {
    loading.value = false
  }
}
</script>
