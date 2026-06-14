<template>
  <div v-loading="loading">
    <el-row :gutter="16" class="stat-row">
      <el-col :span="6" v-for="item in statCards" :key="item.title">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-title">{{ item.title }}</div>
          <div class="stat-value" :style="{ color: item.color }">{{ item.value }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16" style="margin-top: 16px">
      <el-col :span="12">
        <el-card header="无人机状态分布">
          <div v-for="(count, name) in data?.droneByStatus || {}" :key="name" class="bar-row">
            <span class="bar-label">{{ name }}</span>
            <el-progress :percentage="percent(count)" :stroke-width="18" :format="() => String(count)" />
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card header="任务概况">
          <el-descriptions :column="1" border>
            <el-descriptions-item label="待执行">{{ data?.missionPending ?? 0 }}</el-descriptions-item>
            <el-descriptions-item label="进行中">{{ data?.missionRunning ?? 0 }}</el-descriptions-item>
            <el-descriptions-item label="已完成">{{ data?.missionCompleted ?? 0 }}</el-descriptions-item>
            <el-descriptions-item label="在岗飞手">{{ data?.pilotTotal ?? 0 }}</el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { getDashboard } from '../api'

const loading = ref(false)
const data = ref(null)

const statCards = computed(() => [
  { title: '无人机总数', value: data.value?.droneTotal ?? 0, color: '#409eff' },
  { title: '空闲设备', value: data.value?.droneIdle ?? 0, color: '#67c23a' },
  { title: '任务中', value: data.value?.droneInMission ?? 0, color: '#e6a23c' },
  { title: '进行中任务', value: data.value?.missionRunning ?? 0, color: '#f56c6c' }
])

function percent(count) {
  const total = data.value?.droneTotal || 1
  return Math.round((count / total) * 100)
}

onMounted(async () => {
  loading.value = true
  try {
    data.value = await getDashboard()
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.stat-card { text-align: center; }
.stat-title { color: #909399; font-size: 14px; margin-bottom: 8px; }
.stat-value { font-size: 32px; font-weight: 700; }
.bar-row { margin-bottom: 16px; }
.bar-label { display: inline-block; width: 60px; margin-bottom: 4px; color: #606266; }
</style>
