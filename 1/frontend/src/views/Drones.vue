<template>
  <el-card>
    <div class="toolbar">
      <el-input v-model="query.keyword" placeholder="序列号/型号" clearable style="width: 200px" @clear="load" />
      <el-select v-model="query.status" placeholder="状态" clearable style="width: 120px" @change="load">
        <el-option v-for="s in DRONE_STATUS" :key="s.value" :label="s.label" :value="s.value" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="success" @click="openForm()">新增无人机</el-button>
    </div>

    <el-table :data="tableData" v-loading="loading" stripe style="margin-top: 16px">
      <el-table-column prop="sn" label="序列号" width="140" />
      <el-table-column prop="model" label="型号" />
      <el-table-column prop="brand" label="品牌" width="100" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="typeOf(DRONE_STATUS, row.status)">{{ labelOf(DRONE_STATUS, row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="batteryPercent" label="电量%" width="90" />
      <el-table-column prop="maxFlightMin" label="续航(分)" width="90" />
      <el-table-column prop="location" label="位置" show-overflow-tooltip />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openForm(row)">编辑</el-button>
          <el-button link type="danger" @click="onDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      class="pager"
      v-model:current-page="query.pageNum"
      v-model:page-size="query.pageSize"
      :total="total"
      layout="total, prev, pager, next"
      @current-change="load"
    />
  </el-card>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑无人机' : '新增无人机'" width="480px">
    <el-form :model="form" label-width="100px">
      <el-form-item label="序列号" required><el-input v-model="form.sn" /></el-form-item>
      <el-form-item label="型号" required><el-input v-model="form.model" /></el-form-item>
      <el-form-item label="品牌"><el-input v-model="form.brand" /></el-form-item>
      <el-form-item label="状态">
        <el-select v-model="form.status" style="width: 100%">
          <el-option v-for="s in DRONE_STATUS" :key="s.value" :label="s.label" :value="s.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="电量%"><el-input-number v-model="form.batteryPercent" :min="0" :max="100" style="width: 100%" /></el-form-item>
      <el-form-item label="续航(分)"><el-input-number v-model="form.maxFlightMin" :min="1" style="width: 100%" /></el-form-item>
      <el-form-item label="位置"><el-input v-model="form.location" /></el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="onSubmit">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { droneApi } from '../api'
import { DRONE_STATUS, labelOf, typeOf } from '../utils/constants'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const dialogVisible = ref(false)
const query = reactive({ pageNum: 1, pageSize: 10, keyword: '', status: null })
const form = reactive({ id: null, sn: '', model: '', brand: '', status: 0, batteryPercent: 100, maxFlightMin: 30, location: '' })

async function load() {
  loading.value = true
  try {
    const res = await droneApi.page(query)
    tableData.value = res.records
    total.value = res.total
  } finally {
    loading.value = false
  }
}

function openForm(row) {
  if (row) Object.assign(form, row)
  else Object.assign(form, { id: null, sn: '', model: '', brand: '', status: 0, batteryPercent: 100, maxFlightMin: 30, location: '' })
  dialogVisible.value = true
}

async function onSubmit() {
  if (form.id) await droneApi.update(form)
  else await droneApi.create(form)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}

async function onDelete(id) {
  await ElMessageBox.confirm('确认删除该无人机？', '提示', { type: 'warning' })
  await droneApi.remove(id)
  ElMessage.success('已删除')
  load()
}

onMounted(load)
</script>

<style scoped>
.toolbar { display: flex; gap: 12px; flex-wrap: wrap; }
.pager { margin-top: 16px; justify-content: flex-end; }
</style>
