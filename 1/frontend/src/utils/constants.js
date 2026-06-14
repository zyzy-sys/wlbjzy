export const DRONE_STATUS = [
  { value: 0, label: '空闲', type: 'success' },
  { value: 1, label: '任务中', type: 'warning' },
  { value: 2, label: '维护', type: 'info' },
  { value: 3, label: '离线', type: 'danger' }
]

export const PILOT_LEVEL = [
  { value: 1, label: '初级' },
  { value: 2, label: '中级' },
  { value: 3, label: '高级' }
]

export const MISSION_STATUS = [
  { value: 0, label: '待执行', type: 'info' },
  { value: 1, label: '进行中', type: 'warning' },
  { value: 2, label: '已完成', type: 'success' },
  { value: 3, label: '已取消', type: 'danger' }
]

export function labelOf(list, value) {
  return list.find((i) => i.value === value)?.label ?? value
}

export function typeOf(list, value) {
  return list.find((i) => i.value === value)?.type ?? 'info'
}
