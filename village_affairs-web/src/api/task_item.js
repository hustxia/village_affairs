import request, { toPageData } from '@/utils/request'

// 任务明细接口：task_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTaskItemList(params) {
  return request({
    url: '/api/demo/task_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getTaskItemOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/task_item/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportTaskItem(params) {
  return request({
    url: '/api/demo/task_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTaskItemDetail(id) {
  return request({
    url: `/api/demo/task_item/${id}`,
    method: 'get'
  })
}
export function createTaskItem(data) {
  return request({
    url: '/api/demo/task_item',
    method: 'post',
    data
  })
}
export function updateTaskItem(id, data) {
  return request({
    url: '/api/demo/task_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTaskItem(id) {
  return request({
    url: `/api/demo/task_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
