import request, { toPageData } from '@/utils/request'

// 任务管理接口：task（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTaskList(params) {
  return request({
    url: '/api/demo/task/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportTask(params) {
  return request({
    url: '/api/demo/task/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTaskDetail(id) {
  return request({
    url: `/api/demo/task/${id}`,
    method: 'get'
  })
}
export function createTask(data) {
  return request({
    url: '/api/demo/task',
    method: 'post',
    data
  })
}
export function updateTask(id, data) {
  return request({
    url: '/api/demo/task',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTask(id) {
  return request({
    url: `/api/demo/task/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
