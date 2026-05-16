<template>
  <div class="min-h-screen bg-gray-50 flex flex-col">
    <!-- Header -->
    <header class="bg-white shadow-sm sticky top-0 z-50">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
        <h1 class="text-2xl font-bold bg-clip-text text-transparent bg-gradient-to-r from-indigo-600 to-purple-600">销售数据分析大盘</h1>
        <button @click="logout" class="text-gray-600 hover:text-red-500 font-medium transition-colors duration-200 flex items-center gap-2">
          <span>退出登录</span>
          <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="w-5 h-5">
            <path stroke-linecap="round" stroke-linejoin="round" d="M15.75 9V5.25A2.25 2.25 0 0 0 13.5 3h-6a2.25 2.25 0 0 0-2.25 2.25v13.5A2.25 2.25 0 0 0 7.5 21h6a2.25 2.25 0 0 0 2.25-2.25V15M12 9l-3 3m0 0 3 3m-3-3h12.75" />
          </svg>
        </button>
      </div>
    </header>

    <!-- Content -->
    <main class="flex-grow p-6">
      <div class="max-w-7xl mx-auto grid grid-cols-1 md:grid-cols-2 gap-8">
        
        <!-- Bar Chart -->
        <div class="bg-white p-6 rounded-xl shadow-lg border border-gray-100 hover:shadow-xl transition-shadow duration-300">
          <h2 class="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
            <span class="w-2 h-6 bg-indigo-500 rounded-full"></span>
            各分类销售总额
          </h2>
          <div ref="barChart" class="w-full h-80"></div>
        </div>

         <!-- Pie Chart -->
        <div class="bg-white p-6 rounded-xl shadow-lg border border-gray-100 hover:shadow-xl transition-shadow duration-300">
          <h2 class="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
             <span class="w-2 h-6 bg-purple-500 rounded-full"></span>
            区域销售占比
          </h2>
          <div ref="pieChart" class="w-full h-80"></div>
        </div>

         <!-- Line Chart -->
        <div class="col-span-1 md:col-span-2 bg-white p-6 rounded-xl shadow-lg border border-gray-100 hover:shadow-xl transition-shadow duration-300">
           <h2 class="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
             <span class="w-2 h-6 bg-pink-500 rounded-full"></span>
             销售趋势分析
          </h2>
          <div ref="lineChart" class="w-full h-96"></div>
        </div>

      </div>
    </main>
    
    <footer class="bg-white border-t border-gray-200 py-6 text-center text-gray-500 text-sm">
        <p>© 2026 数据分析平台 - 自动生成报告</p>
    </footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'
import axios from 'axios'
import { useRouter } from 'vue-router'

const router = useRouter()
const barChart = ref(null)
const pieChart = ref(null)
const lineChart = ref(null)

const logout = () => {
  router.push('/login')
}

const initCharts = (data) => {
  // 1. Bar Chart: Category Sales
  const barInstance = echarts.init(barChart.value)
  const categoryKeys = Object.keys(data.categorySales)
  const categoryValues = Object.values(data.categorySales)
  
  barInstance.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { type: 'category', data: categoryKeys },
    yAxis: { type: 'value' },
    series: [{
      data: categoryValues,
      type: 'bar',
      itemStyle: { color: '#6366f1' }, // Indigo-500
      showBackground: true,
      backgroundStyle: { color: 'rgba(180, 180, 180, 0.2)' }
    }]
  })

  // 2. Pie Chart: Region Sales
  const pieInstance = echarts.init(pieChart.value)
  const regionData = Object.entries(data.regionSales).map(([name, value]) => ({ name, value }))
  
  pieInstance.setOption({
    tooltip: { trigger: 'item' },
    legend: { bottom: '0%' },
    series: [{
      name: '区域销售',
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      itemStyle: {
        borderRadius: 10,
        borderColor: '#fff',
        borderWidth: 2
      },
      label: { show: false, position: 'center' },
      emphasis: {
        label: { show: true, fontSize: 20, fontWeight: 'bold' }
      },
      data: regionData
    }]
  })

  // 3. Line Chart: Date Trend
  const lineInstance = echarts.init(lineChart.value)
  // Sort dates
  const sortedDates = Object.keys(data.dateSales).sort()
  const dateValues = sortedDates.map(date => data.dateSales[date])

  lineInstance.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { 
      type: 'category', 
      data: sortedDates,
      boundaryGap: false
    },
    yAxis: { type: 'value' },
    series: [{
      data: dateValues,
      type: 'line',
      smooth: true,
      areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: 'rgba(236, 72, 153, 0.5)' }, // Pink-500 start
          { offset: 1, color: 'rgba(236, 72, 153, 0.0)' } // Pink-500 end
        ])
      },
      lineStyle: { color: '#ec4899' } // Pink-500
    }]
  })
  
  // Resize handler
  window.addEventListener('resize', () => {
      barInstance.resize()
      pieInstance.resize()
      lineInstance.resize()
  })
}

onMounted(async () => {
    try {
        const response = await axios.get('/api/analysis')
        if (response.status === 200) {
            initCharts(response.data)
        }
    } catch (e) {
        console.error("Failed to fetch data", e)
    }
})
</script>
