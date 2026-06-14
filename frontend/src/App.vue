<template>
  <el-container class="app-shell">
    <el-header class="topbar">
      <RouterLink class="brand" to="/">校园活动管理系统</RouterLink>
      <nav>
        <RouterLink to="/">活动</RouterLink>
        <RouterLink to="/dashboard">数据看板</RouterLink>
        <RouterLink v-if="auth.isLoggedIn" to="/activities/new">发布活动</RouterLink>
        <RouterLink v-if="auth.isLoggedIn" to="/profile">个人中心</RouterLink>
        <RouterLink v-if="!auth.isLoggedIn" to="/login">登录</RouterLink>
        <el-button v-else text @click="logout">退出</el-button>
      </nav>
    </el-header>
    <el-main>
      <RouterView />
    </el-main>
  </el-container>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useAuthStore } from './stores/auth'

const auth = useAuthStore()
const router = useRouter()

function logout() {
  auth.logout()
  router.push('/')
}
</script>

