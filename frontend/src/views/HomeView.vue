<template>
  <section class="page-head">
    <div>
      <h1>活动列表</h1>
      <p>浏览、报名、收藏你感兴趣的校园活动。</p>
    </div>
    <el-input v-model="keyword" placeholder="搜索标题或分类" clearable @input="load" />
  </section>

  <section class="activity-grid">
    <el-card v-for="item in activities" :key="item.id" class="activity-card">
      <div class="card-title">{{ item.title }}</div>
      <div class="muted">{{ item.category }} · {{ item.location }}</div>
      <p>{{ item.description }}</p>
      <div class="meta">
        <span>报名 {{ item.registrationCount }}/{{ item.capacity }}</span>
        <span>收藏 {{ item.favoriteCount }}</span>
      </div>
      <RouterLink :to="`/activities/${item.id}`">
        <el-button type="primary">查看详情</el-button>
      </RouterLink>
    </el-card>
  </section>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import http from '../api/http'

const activities = ref([])
const keyword = ref('')

async function load() {
  const res = await http.get('/activities', { params: { keyword: keyword.value } })
  activities.value = res.data || []
}

onMounted(load)
</script>

