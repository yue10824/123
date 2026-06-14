<template>
  <section class="profile-grid">
    <el-card>
      <template #header>个人信息管理</template>
      <el-form label-position="top">
        <el-form-item label="用户名"><el-input :model-value="auth.user?.username" disabled /></el-form-item>
        <el-form-item label="昵称"><el-input v-model="profile.nickname" /></el-form-item>
        <el-form-item label="手机号"><el-input v-model="profile.phone" /></el-form-item>
        <el-form-item label="个人简介"><el-input v-model="profile.bio" type="textarea" /></el-form-item>
        <el-button type="primary" @click="save">保存资料</el-button>
      </el-form>
    </el-card>

    <el-card>
      <template #header>我的报名</template>
      <el-table :data="registrations">
        <el-table-column prop="activityTitle" label="活动" />
        <el-table-column prop="status" label="状态" />
        <el-table-column prop="createdAt" label="报名时间" />
      </el-table>
    </el-card>

    <el-card>
      <template #header>我的收藏</template>
      <el-table :data="favorites">
        <el-table-column prop="activityTitle" label="活动" />
        <el-table-column prop="category" label="分类" />
        <el-table-column prop="location" label="地点" />
      </el-table>
    </el-card>
  </section>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import http from '../api/http'
import { useAuthStore } from '../stores/auth'

const auth = useAuthStore()
const profile = reactive({ nickname: '', phone: '', bio: '' })
const registrations = ref([])
const favorites = ref([])

async function load() {
  const me = (await http.get('/users/me')).data
  Object.assign(profile, me)
  auth.user = me
  localStorage.setItem('user', JSON.stringify(me))
  registrations.value = (await http.get('/users/me/registrations')).data
  favorites.value = (await http.get('/users/me/favorites')).data
}

async function save() {
  const res = await http.put('/users/me', profile)
  if (res.success) {
    ElMessage.success('保存成功')
    load()
  }
}

onMounted(load)
</script>

