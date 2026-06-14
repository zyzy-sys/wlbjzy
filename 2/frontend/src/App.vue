
<template>
  <div class="container-fluid">
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
      <a class="navbar-brand" href="#">无人机管理平台</a>
      <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav">
          <li class="nav-item active">
            <a class="nav-link" href="#" @click="showHome = true; showDroneList = false; showAddForm = false;">首页</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="#" @click="showDroneList = true; showHome = false; showAddForm = false;">无人机列表</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="#" @click="showAddForm = true; showHome = false; showDroneList = false;">添加无人机</a>
          </li>
        </ul>
      </div>
    </nav>

    <div class="mt-4">
      <div v-if="showHome">
        <HomeView @navigate="handleNavigate" />
      </div>
      <div v-else-if="showDroneList">
        <DroneList @edit="handleEdit" @delete="handleDelete" />
      </div>
      <div v-else-if="showAddForm">
        <DroneForm :drone="editingDrone" @submit="handleAdd" @cancel="handleCancel" />
      </div>
    </div>
  </div>
</template>

<script>
import { ref, reactive } from 'vue'
import HomeView from './components/HomeView.vue'
import DroneList from './components/DroneList.vue'
import DroneForm from './components/DroneForm.vue'

export default {
  name: 'App',
  components: {
    HomeView,
    DroneList,
    DroneForm
  },
  setup() {
    const showHome = ref(true)
    const showDroneList = ref(false)
    const showAddForm = ref(false)
    const editingDrone = reactive({})

    const handleNavigate = (view) => {
      showHome.value = view === 'home'
      showDroneList.value = view === 'list'
      showAddForm.value = view === 'add'
    }

    const handleEdit = (drone) => {
      Object.assign(editingDrone, drone)
      showAddForm.value = true
      showDroneList.value = false
      showHome.value = false
    }

    const handleDelete = () => {
      showDroneList.value = false
      showDroneList.value = true
    }

    const handleAdd = () => {
      showAddForm.value = false
      showDroneList.value = true
      Object.keys(editingDrone).forEach(key => delete editingDrone[key])
    }

    const handleCancel = () => {
      showAddForm.value = false
      showHome.value = true
      Object.keys(editingDrone).forEach(key => delete editingDrone[key])
    }

    return {
      showHome,
      showDroneList,
      showAddForm,
      editingDrone,
      handleNavigate,
      handleEdit,
      handleDelete,
      handleAdd,
      handleCancel
    }
  }
}
</script>
