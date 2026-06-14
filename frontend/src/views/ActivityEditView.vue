<template>
  <section class="panel form-page">
    <h1>{{ isEdit ? '编辑活动' : '发布活动' }}</h1>
    <el-form label-position="top">
      <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
      <el-form-item label="分类"><el-input v-model="form.category" /></el-form-item>
      <el-form-item label="地点"><el-input v-model="form.location" /></el-form-item>
      <el-form-item label="开始时间"><el-date-picker v-model="form.startTime" type="datetime" value-format="YYYY-MM-DDTHH:mm:ss" /></el-form-item>
      <el-form-item label="结束时间"><el-date-picker v-model="form.endTime" type="datetime" value-format="YYYY-MM-DDTHH:mm:ss" /></el-form-item>
      <el-form-item label="人数上限"><el-input-number v-model="form.capacity" :min="1" /></el-form-item>
      <el-form-item label="活动描述"><el-input v-model="form.description" type="textarea" :rows="5" /></el-form-item>
      <div class="actions">
        <el-button @click="generateCopy">AI 生成文案</el-button>
        <el-button type="primary" @click="save">保存</el-button>
        <el-button v-if="isEdit" type="danger" @click="remove">删除</el-button>
      </div>
    </el-form>
  </section>
</template>

<script setup>
import { computed, onMounted, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import http from '../api/http'

const route = useRoute()
const router = useRouter()
const isEdit = computed(() => Boolean(route.params.id))
const form = reactive({
  title: '',
  category: '',
  location: '',
  startTime: '',
  endTime: '',
  capacity: 30,
  description: ''
})

async function load() {
  if (!isEdit.value) return
  Object.assign(form, (await http.get(`/activities/${route.params.id}`)).data)
}

async function save() {
  const res = isEdit.value
    ? await http.put(`/activities/${route.params.id}`, form)
    : await http.post('/activities', form)
  if (res.success) {
    ElMessage.success('保存成功')
    router.push(`/activities/${res.data.id}`)
  } else {
    ElMessage.error(res.message)
  }
}

async function remove() {
  await ElMessageBox.confirm('确定删除该活动吗？')
  const res = await http.delete(`/activities/${route.params.id}`)
  if (res.success) router.push('/')
}

async function generateCopy() {
  const res = await http.post('/ai/activity-copy', { title: form.title, category: form.category })
  form.description = res.data.content
}

onMounted(load)
</script>

