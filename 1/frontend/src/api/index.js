0import request from './request'

export const getDashboard = () => request.get('/dashboard')

export const droneApi = {
  page: (params) => request.get('/drones', { params }),
  create: (data) => request.post('/drones', data),
  update: (data) => request.put('/drones', data),
  remove: (id) => request.delete(`/drones/${id}`)
}

export const pilotApi = {
  page: (params) => request.get('/pilots', { params }),
  list: () => request.get('/pilots/list'),
  create: (data) => request.post('/pilots', data),
  update: (data) => request.put('/pilots', data),
  remove: (id) => request.delete(`/pilots/${id}`)
}

export const missionApi = {
  page: (params) => request.get('/missions', { params }),
  create: (data) => request.post('/missions', data),
  update: (data) => request.put('/missions', data),
  updateStatus: (id, status) => request.patch(`/missions/${id}/status`, { status }),
  remove: (id) => request.delete(`/missions/${id}`)
}
