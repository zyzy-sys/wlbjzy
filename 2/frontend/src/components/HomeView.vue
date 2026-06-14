
<template>
  <div class="jumbotron">
    <h1 class="display-4">欢迎使用无人机管理平台</h1>
    <p class="lead">本平台提供无人机信息的录入、查询、修改和删除功能。</p>
    <hr class="my-4">
    <p>无人机属性由AI自动生成，支持SQLite和MySQL数据库切换。</p>
    <div class="row mt-4">
      <div class="col-md-4">
        <div class="card">
          <div class="card-body">
            <h5 class="card-title">📋 无人机管理</h5>
            <p class="card-text">管理无人机的基本信息，包括型号、名称、飞行参数等。</p>
            <button class="btn btn-primary" @click="$emit('navigate', 'list')">查看列表</button>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card">
          <div class="card-body">
            <h5 class="card-title">➕ 添加无人机</h5>
            <p class="card-text">录入新的无人机信息，AI将自动生成相关属性。</p>
            <button class="btn btn-success" @click="$emit('navigate', 'add')">添加</button>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card">
          <div class="card-body">
            <h5 class="card-title">📊 统计信息</h5>
            <p class="card-text">当前共有 {{ droneCount }} 架无人机。</p>
            <button class="btn btn-info" @click="refreshCount">刷新统计</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'

export default {
  name: 'HomeView',
  emits: ['navigate'],
  setup() {
    const droneCount = ref(0)

    const refreshCount = async () => {
      try {
        const response = await axios.get('/api/drones/count')
        if (response.data.code === 200) {
          droneCount.value = response.data.data
        }
      } catch (error) {
        console.error('获取无人机数量失败:', error)
      }
    }

    onMounted(() => {
      refreshCount()
    })

    return {
      droneCount,
      refreshCount
    }
  }
}
</script>
