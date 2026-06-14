<template>
  <el-card>
    <div class="toolbar">
      <el-input v-model="query.keyword" placeholder="任务编号/标题" clearable style="width: 200px" />
      <el-select v-model="query.status" placeholder="状态" clearable style="width: 120px">
        <el-option v-for="s in MISSION_STATUS" :key="s.value" :label="s.label" :value="s.value" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="success" @click="openForm()">新建任务</el-button>
    </div>

    <el-table :data="tableData" v-loading="loading" stripe style="margin-top: 16px">
      <el-table-column prop="missionNo" label="任务编号" width="150" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="droneSn" label="无人机" width="130" />
      <el-table-column prop="pilotName" label="飞手" width="90" />
      <el-table-column prop="area" label="作业区域" show-overflow-tooltip />
      <el-table-column prop="planStart" label="计划开始" width="170" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="typeOf(MISSION_STATUS, row.status)">{{ labelOf(MISSION_STATUS, row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="220" fixed="right">
        <template #default="{ row }">
          <el-button v-if="row.status === 0" link type="warning" @click="setStatus(row.id, 1)">开始</el-button>
          <el-button v-if="row.status === 1" link type="success" @click="setStatus(row.id, 2)">完成</el-button>
          <el-button link type="primary" @click="openForm(row)">编辑</el-button>
          <el-button link type="danger" @click="onDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" v-model:current-page="query.pageNum" :total="total" layout="total, prev, pager, next" @current-change="load" />
  </el-card>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑任务' : '新建任务'" width="520px">
    <el-form :model="form" label-width="100px">
      <el-form-item label="任务编号" required><el-input v-model="form.missionNo" :disabled="!!form.id" /></el-form-item>
      <el-form-item label="标题" required><el-input v-model="form.title" /></el-form-item>
      <el-form-item label="无人机" required>
        <el-select v-model="form.droneId" style="width: 100%">
          <el-option v-for="d in drones" :key="d.id" :label="`${d.sn} (${d.model})`" :value="d.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="飞手" required>
        <el-select v-model="form.pilotId" style="width: 100%">
          <el-option v-for="p in pilots" :key="p.id" :label="p.name" :value="p.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="作业区域"><el-input v-model="form.area" /></el-form-item>
      <el-form-item label="计划开始" required>
        <el-date-picker v-model="form.planStart" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
      </el-form-item>
      <el-form-item label="计划结束" required>
        <el-date-picker v-model="form.planEnd" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
      </el-form-item>
      <el-form-item label="备注"><el-input v-model="form.remark" type="textarea" /></el-form-item>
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
import { missionApi, droneApi, pilotApi } from '../api'
import { MISSION_STATUS, labelOf, typeOf } from '../utils/constants'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const drones = ref([])
const pilots = ref([])
const dialogVisible = ref(false)
const query = reactive({ pageNum: 1, pageSize: 10, keyword: '', status: null })
const form = reactive({
  id: null, missionNo: '', title: '', droneId: null, pilotId: null,
  area: '', planStart: '', planEnd: '', status: 0, remark: ''
})

async function loadOptions() {
  const [droneRes, pilotList] = await Promise.all([
    droneApi.page({ pageNum: 1, pageSize: 100 }),
    pilotApi.list()
  ])
  drones.value = droneRes.records
  pilots.value = pilotList
}

async function load() {
  loading.value = true
  try {
    const res = await missionApi.page(query)
    tableData.value = res.records
    total.value = res.total
  } finally {
    loading.value = false
  }
}

function openForm(row) {
  if (row) {
    Object.assign(form, {
      id: row.id, missionNo: row.missionNo, title: row.title,
      droneId: row.droneId, pilotId: row.pilotId, area: row.area,
      planStart: row.planStart, planEnd: row.planEnd, status: row.status, remark: row.remark
    })
  } else {
    Object.assign(form, {
      id: null, missionNo: 'MSN' + Date.now(), title: '', droneId: null, pilotId: null,
      area: '', planStart: '', planEnd: '', status: 0, remark: ''
    })
  }
  dialogVisible.value = true
}

async function onSubmit() {
  const payload = { ...form }
  if (form.id) await missionApi.update(payload)
  else await missionApi.create(payload)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}

async function setStatus(id, status) {
  await missionApi.updateStatus(id, status)
  ElMessage.success('状态已更新')
  load()
}

async function onDelete(id) {
  await ElMessageBox.confirm('确认删除该任务？', '提示', { type: 'warning' })
  await missionApi.remove(id)
  ElMessage.success('已删除')
  load()
}

onMounted(() => {
  loadOptions()
  load()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 12px; flex-wrap: wrap; }
.pager { margin-top: 16px; justify-content: flex-end; }
</style>
