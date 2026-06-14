<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="logo">
        <el-icon :size="28"><Promotion /></el-icon>
        <span>无人机管理平台</span>
      </div>
      <el-menu :default-active="route.path" router background-color="#001529" text-color="#fff" active-text-color="#409eff">
        <el-menu-item index="/dashboard">
          <el-icon><DataAnalysis /></el-icon>
          <span>数据概览</span>
        </el-menu-item>
        <el-menu-item index="/drones">
          <el-icon><Cpu /></el-icon>
          <span>无人机管理</span>
        </el-menu-item>
        <el-menu-item index="/pilots">
          <el-icon><User /></el-icon>
          <span>飞手管理</span>
        </el-menu-item>
        <el-menu-item index="/missions">
          <el-icon><MapLocation /></el-icon>
          <span>飞行任务</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <h2>{{ route.meta.title }}</h2>
      </el-header>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute } from 'vue-router'
const route = useRoute()
</script>

<style scoped>
.layout { min-height: 100vh; }
.aside { background: #001529; }
.logo {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  color: #fff;
  font-size: 16px;
  font-weight: 600;
  border-bottom: 1px solid #0d2137;
}
.header {
  background: #fff;
  display: flex;
  align-items: center;
  box-shadow: 0 1px 4px rgba(0,0,0,.08);
}
.header h2 { font-size: 18px; font-weight: 500; color: #303133; }
.main { padding: 20px; }
</style>
