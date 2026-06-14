<template>
  <section class="page-head">
    <div>
      <h1>数据看板</h1>
      <p>活动数量、报名趋势和热门活动可视化展示。</p>
    </div>
  </section>
  <section class="stats">
    <el-card><strong>{{ overview.activityCount || 0 }}</strong><span>活动数量</span></el-card>
    <el-card><strong>{{ overview.registrationCount || 0 }}</strong><span>报名总数</span></el-card>
  </section>
  <section class="chart-grid">
    <el-card><div ref="categoryChart" class="chart"></div></el-card>
    <el-card><div ref="popularChart" class="chart"></div></el-card>
  </section>
</template>

<script setup>
import { nextTick, onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import http from '../api/http'

const overview = ref({})
const categoryChart = ref(null)
const popularChart = ref(null)

async function load() {
  overview.value = (await http.get('/stats/overview')).data
  await nextTick()
  const categories = overview.value.categoryCounts || {}
  echarts.init(categoryChart.value).setOption({
    title: { text: '分类统计' },
    tooltip: {},
    xAxis: { type: 'category', data: Object.keys(categories) },
    yAxis: { type: 'value' },
    series: [{ type: 'bar', data: Object.values(categories), itemStyle: { color: '#2563eb' } }]
  })
  const popular = overview.value.popularActivities || []
  echarts.init(popularChart.value).setOption({
    title: { text: '热门活动报名数' },
    tooltip: {},
    xAxis: { type: 'category', data: popular.map((item) => item.title) },
    yAxis: { type: 'value' },
    series: [{ type: 'bar', data: popular.map((item) => item.registrations), itemStyle: { color: '#16a34a' } }]
  })
}

onMounted(load)
</script>

