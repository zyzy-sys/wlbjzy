
<template>
  <div>
    <div class="row mb-4">
      <div class="col-md-6">
        <h2>无人机列表</h2>
      </div>
      <div class="col-md-6">
        <div class="input-group">
          <input type="text" class="form-control" placeholder="搜索无人机..." v-model="searchKeyword" @keyup.enter="searchDrones">
          <div class="input-group-append">
            <button class="btn btn-primary" @click="searchDrones">搜索</button>
          </div>
        </div>
      </div>
    </div>

    <table class="table table-striped table-bordered">
      <thead class="thead-dark">
        <tr>
          <th>ID</th>
          <th>型号</th>
          <th>名称</th>
          <th>最大飞行高度</th>
          <th>最大飞行速度</th>
          <th>续航时间</th>
          <th>状态</th>
          <th>制造商</th>
          <th>分类</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="drone in drones" :key="drone.id">
          <td>{{ drone.id }}</td>
          <td>{{ drone.model }}</td>
          <td>{{ drone.name }}</td>
          <td>{{ drone.maxAltitude }} 米</td>
          <td>{{ drone.maxSpeed }} km/h</td>
          <td>{{ drone.flightDuration }} 分钟</td>
          <td>
            <span :class="getStatusClass(drone.status)" class="badge">
              {{ drone.status }}
            </span>
          </td>
          <td>{{ drone.manufacturer }}</td>
          <td>{{ drone.category }}</td>
          <td>
            <button class="btn btn-sm btn-primary mr-2" @click="editDrone(drone)">编辑</button>
            <button class="btn btn-sm btn-danger" @click="deleteDrone(drone.id)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>

    <div v-if="drones.length === 0" class="text-center text-muted">
      <p>暂无无人机数据</p>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'

export default {
  name: 'DroneList',
  emits: ['edit', 'delete'],
  setup(props, { emit }) {
    const drones = ref([])
    const searchKeyword = ref('')

    const loadDrones = async () => {
      try {
        const response = await axios.get('/api/drones')
        if (response.data.code === 200) {
          drones.value = response.data.data
        }
      } catch (error) {
        console.error('获取无人机列表失败:', error)
      }
    }

    const searchDrones = async () => {
      if (!searchKeyword.value.trim()) {
        loadDrones()
        return
      }
      try {
        const response = await axios.get(`/api/drones/search?keyword=${searchKeyword.value}`)
        if (response.data.code === 200) {
          drones.value = response.data.data
        }
      } catch (error) {
        console.error('搜索无人机失败:', error)
      }
    }

    const editDrone = (drone) => {
      emit('edit', drone)
    }

    const deleteDrone = async (id) => {
      if (!confirm('确定要删除该无人机吗？')) {
        return
      }
      try {
        const response = await axios.delete(`/api/drones/${id}`)
        if (response.data.code === 200) {
          alert('删除成功')
          loadDrones()
          emit('delete')
        } else {
          alert(response.data.message)
        }
      } catch (error) {
        console.error('删除无人机失败:', error)
        alert('删除失败')
      }
    }

    const getStatusClass = (status) => {
      switch (status) {
        case '可用': return 'badge-success'
        case '维修中': return 'badge-warning'
        case '已报废': return 'badge-danger'
        default: return 'badge-secondary'
      }
    }

    onMounted(() => {
      loadDrones()
    })

    return {
      drones,
      searchKeyword,
      loadDrones,
      searchDrones,
      editDrone,
      deleteDrone,
      getStatusClass
    }
  }
}
</script>
