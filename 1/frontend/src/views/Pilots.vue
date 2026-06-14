<template>
  <el-card>
    <div class="toolbar">
      <el-input v-model="query.keyword" placeholder="姓名/电话" clearable style="width: 200px" />
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="success" @click="openForm()">新增飞手</el-button>
    </div>

    <el-table :data="tableData" v-loading="loading" stripe style="margin-top: 16px">
      <el-table-column prop="name" label="姓名" width="100" />
      <el-table-column prop="phone" label="电话" width="130" />
      <el-table-column prop="licenseNo" label="执照编号" />
      <el-table-column label="等级" width="80">
        <template #default="{ row }">{{ labelOf(PILOT_LEVEL, row.level) }}</template>
      </el-table-column>
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '在岗' : '停用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openForm(row)">编辑</el-button>
          <el-button link type="danger" @click="onDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" v-model:current-page="query.pageNum" :total="total" layout="total, prev, pager, next" @current-change="load" />
  </el-card>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑飞手' : '新增飞手'" width="480px">
    <el-form :model="form" label-width="100px">
      <el-form-item label="姓名" required><el-input v-model="form.name" /></el-form-item>
      <el-form-item label="电话" required><el-input v-model="form.phone" /></el-form-item>
      <el-form-item label="执照编号" required><el-input v-model="form.licenseNo" /></el-form-item>
      <el-form-item label="等级">
        <el-select v-model="form.level" style="width: 100%">
          <el-option v-for="l in PILOT_LEVEL" :key="l.value" :label="l.label" :value="l.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态">
        <el-radio-group v-model="form.status">
          <el-radio :value="1">在岗</el-radio>
          <el-radio :value="0">停用</el-radio>
        </el-radio-group>
      </el-form-item>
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
import { pilotApi } from '../api'
import { PILOT_LEVEL, labelOf } from '../utils/constants'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const dialogVisible = ref(false)
const query = reactive({ pageNum: 1, pageSize: 10, keyword: '' })
const form = reactive({ id: null, name: '', phone: '', licenseNo: '', level: 1, status: 1 })

async function load() {
  loading.value = true
  try {
    const res = await pilotApi.page(query)
    tableData.value = res.records
    total.value = res.total
  } finally {
    loading.value = false
  }
}

function openForm(row) {
  if (row) Object.assign(form, row)
  else Object.assign(form, { id: null, name: '', phone: '', licenseNo: '', level: 1, status: 1 })
  dialogVisible.value = true
}

async function onSubmit() {
  if (form.id) await pilotApi.update(form)
  else await pilotApi.create(form)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}

async function onDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await pilotApi.remove(id)
  ElMessage.success('已删除')
  load()
}

onMounted(load)
</script>

<style scoped>
.toolbar { display: flex; gap: 12px; }
.pager { margin-top: 16px; justify-content: flex-end; }
</style>
