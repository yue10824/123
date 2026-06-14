<template>
  <section v-if="activity" class="detail-layout">
    <article class="panel">
      <div class="detail-head">
        <div>
          <h1>{{ activity.title }}</h1>
          <p>{{ activity.category }} · {{ activity.location }}</p>
        </div>
        <RouterLink v-if="auth.isLoggedIn" :to="`/activities/${activity.id}/edit`">
          <el-button>编辑</el-button>
        </RouterLink>
      </div>
      <p>{{ activity.description }}</p>
      <el-descriptions border :column="2">
        <el-descriptions-item label="开始时间">{{ activity.startTime }}</el-descriptions-item>
        <el-descriptions-item label="结束时间">{{ activity.endTime }}</el-descriptions-item>
        <el-descriptions-item label="名额">{{ activity.registrationCount }}/{{ activity.capacity }}</el-descriptions-item>
        <el-descriptions-item label="发布人">{{ activity.publisher }}</el-descriptions-item>
      </el-descriptions>
      <div class="actions">
        <el-button type="primary" :disabled="!auth.isLoggedIn" @click="register">报名活动</el-button>
        <el-button :disabled="!auth.isLoggedIn" @click="favorite">收藏活动</el-button>
      </div>
    </article>

    <aside class="panel">
      <h2>评论互动</h2>
      <el-input v-model="comment" type="textarea" :rows="3" placeholder="写下你的评论" />
      <el-button type="primary" :disabled="!auth.isLoggedIn" @click="sendComment">发布评论</el-button>
      <div v-for="item in comments" :key="item.id" class="comment">
        <strong>{{ item.nickname }}</strong>
        <p>{{ item.content }}</p>
        <span>{{ item.createdAt }}</span>
      </div>
    </aside>
  </section>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import http from '../api/http'
import { useAuthStore } from '../stores/auth'

const route = useRoute()
const auth = useAuthStore()
const activity = ref(null)
const comments = ref([])
const comment = ref('')

async function load() {
  activity.value = (await http.get(`/activities/${route.params.id}`)).data
  comments.value = (await http.get(`/comments/activity/${route.params.id}`)).data
}

async function register() {
  const res = await http.post(`/activities/${route.params.id}/registrations`)
  ElMessage[res.success ? 'success' : 'error'](res.message)
  load()
}

async function favorite() {
  await http.post(`/activities/${route.params.id}/favorites`)
  ElMessage.success('已收藏')
  load()
}

async function sendComment() {
  if (!comment.value.trim()) return
  await http.post(`/activities/${route.params.id}/comments`, { content: comment.value })
  comment.value = ''
  load()
}

onMounted(load)
</script>

