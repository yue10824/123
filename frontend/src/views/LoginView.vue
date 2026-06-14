<template>
  <section class="auth-layout">
    <el-card class="auth-card">
      <template #header>{{ isRegister ? '用户注册' : '用户登录' }}</template>
      <el-form label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item v-if="isRegister" label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item v-if="isRegister" label="昵称">
          <el-input v-model="form.nickname" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" show-password />
        </el-form-item>
        <el-button type="primary" class="full" @click="submit">{{ isRegister ? '注册并登录' : '登录' }}</el-button>
        <el-button text class="full" @click="isRegister = !isRegister">
          {{ isRegister ? '已有账号，去登录' : '没有账号，去注册' }}
        </el-button>
      </el-form>
    </el-card>
  </section>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../stores/auth'

const router = useRouter()
const auth = useAuthStore()
const isRegister = ref(false)
const form = reactive({ username: 'demo', password: '123456', email: '', nickname: '' })

async function submit() {
  const res = isRegister.value ? await auth.register(form) : await auth.login(form)
  if (res.success) {
    ElMessage.success('登录成功')
    router.push('/')
  } else {
    ElMessage.error(res.message)
  }
}
</script>

