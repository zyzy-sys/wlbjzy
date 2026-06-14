
<template>
  <div class="row">
    <div class="col-md-8 offset-md-2">
      <h2>{{ isEdit ? '编辑无人机' : '添加无人机' }}</h2>
      <form @submit.prevent="submitForm">
        <div class="form-group">
          <label for="model">无人机型号 *</label>
          <input type="text" class="form-control" id="model" v-model="formData.model" required>
        </div>
        <div class="form-group">
          <label for="name">无人机名称 *</label>
          <input type="text" class="form-control" id="name" v-model="formData.name" required>
        </div>
        <div class="form-group">
          <label for="maxAltitude">最大飞行高度(米) *</label>
          <input type="number" class="form-control" id="maxAltitude" v-model.number="formData.maxAltitude" required>
        </div>
        <div class="form-group">
          <label for="maxSpeed">最大飞行速度(km/h) *</label>
          <input type="number" class="form-control" id="maxSpeed" v-model.number="formData.maxSpeed" required>
        </div>
        <div class="form-group">
          <label for="flightDuration">续航时间(分钟) *</label>
          <input type="number" class="form-control" id="flightDuration" v-model.number="formData.flightDuration" required>
        </div>
        <div class="form-group">
          <label for="status">状态 *</label>
          <select class="form-control" id="status" v-model="formData.status" required>
            <option value="可用">可用</option>
            <option value="维修中">维修中</option>
            <option value="已报废">已报废</option>
          </select>
        </div>
        <div class="form-group">
          <label for="manufacturer">制造商</label>
          <input type="text" class="form-control" id="manufacturer" v-model="formData.manufacturer" placeholder="AI将自动生成">
        </div>
        <div class="form-group">
          <label for="category">分类</label>
          <input type="text" class="form-control" id="category" v-model="formData.category" placeholder="AI将自动生成">
        </div>
        <div class="form-group">
          <label for="weight">重量</label>
          <input type="text" class="form-control" id="weight" v-model="formData.weight" placeholder="AI将自动生成">
        </div>
        <div class="form-group">
          <label for="payload">载重</label>
          <input type="text" class="form-control" id="payload" v-model="formData.payload" placeholder="AI将自动生成">
        </div>
        <div class="form-group">
          <label for="description">描述</label>
          <textarea class="form-control" id="description" v-model="formData.description" rows="3" placeholder="AI将自动生成"></textarea>
        </div>
        <button type="submit" class="btn btn-primary mr-2">{{ isEdit ? '更新' : '添加' }}</button>
        <button type="button" class="btn btn-secondary" @click="$emit('cancel')">取消</button>
      </form>
    </div>
  </div>
</template>

<script>
import { ref, reactive, watch } from 'vue'
import axios from 'axios'

export default {
  name: 'DroneForm',
  props: {
    drone: {
      type: Object,
      default: () => ({})
    }
  },
  emits: ['submit', 'cancel'],
  setup(props, { emit }) {
    const isEdit = ref(false)
    const formData = reactive({
      model: '',
      name: '',
      maxAltitude: null,
      maxSpeed: null,
      flightDuration: null,
      status: '可用',
      manufacturer: '',
      category: '',
      weight: '',
      payload: '',
      description: ''
    })

    watch(() => props.drone, (newDrone) => {
      if (newDrone && newDrone.id) {
        isEdit.value = true
        Object.assign(formData, newDrone)
      } else {
        isEdit.value = false
        Object.keys(formData).forEach(key => {
          formData[key] = key === 'status' ? '可用' : (typeof formData[key] === 'number' ? null : '')
        })
      }
    }, { immediate: true, deep: true })

    const submitForm = async () => {
      try {
        let response
        if (isEdit.value) {
          response = await axios.put(`/api/drones/${formData.id}`, formData)
        } else {
          response = await axios.post('/api/drones', formData)
        }
        if (response.data.code === 200) {
          alert(isEdit.value ? '更新成功' : '添加成功')
          emit('submit')
        } else {
          alert(response.data.message)
        }
      } catch (error) {
        console.error('提交失败:', error)
        alert('提交失败')
      }
    }

    return {
      isEdit,
      formData,
      submitForm
    }
  }
}
</script>
