import { createRouter, createWebHistory } from 'vue-router'
import Layout from '../layout/Layout.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', name: 'Dashboard', component: () => import('../views/Dashboard.vue'), meta: { title: '数据概览' } },
      { path: 'drones', name: 'Drones', component: () => import('../views/Drones.vue'), meta: { title: '无人机管理' } },
      { path: 'pilots', name: 'Pilots', component: () => import('../views/Pilots.vue'), meta: { title: '飞手管理' } },
      { path: 'missions', name: 'Missions', component: () => import('../views/Missions.vue'), meta: { title: '飞行任务' } }
    ]
  }
]

export default createRouter({
  history: createWebHistory(),
  routes
})
