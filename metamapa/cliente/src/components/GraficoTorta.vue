<template>
  <div class="w-full flex justify-center">
    <canvas ref="canvas" width="260" height="260"></canvas>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from "vue";
import { Chart, ArcElement, Tooltip, Legend , PieController} from "chart.js";

Chart.register(ArcElement, Tooltip, Legend, PieController);

const props = defineProps({
  labels: Array,
  data: Array
});

const canvas = ref(null);
let chart = null;

onMounted(() => {
  renderChart();
});

watch(() => props.data, () => {
  renderChart();
});

function renderChart() {
  if (!canvas.value) return;

  if (chart) chart.destroy();

  chart = new Chart(canvas.value, {
    type: "pie",
    data: {
      labels: props.labels,
      datasets: [
        {
          data: props.data,
          backgroundColor: [
            "rgba(16, 185, 129, 0.7)", // verde
            "rgba(239, 68, 68, 0.7)"   // rojo
          ],
          borderColor: "#0f172a",
          borderWidth: 2
        }
      ]
    },
    options: {
      responsive: false,
      plugins: {
        legend: {
          labels: { color: "#ddd" }
        }
      }
    }
  });
}
</script>