import request, { toPageData } from '@/utils/request'

// 督办办理反馈接口：village_task_feedback（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageTaskFeedbackList(params) {
  return request({
    url: '/api/demo/village_task_feedback/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageTaskFeedbackOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_task_feedback/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageTaskFeedback(params) {
  return request({
    url: '/api/demo/village_task_feedback/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageTaskFeedbackDetail(id) {
  return request({
    url: `/api/demo/village_task_feedback/${id}`,
    method: 'get'
  })
}
export function createVillageTaskFeedback(data) {
  return request({
    url: '/api/demo/village_task_feedback',
    method: 'post',
    data
  })
}
export function updateVillageTaskFeedback(id, data) {
  return request({
    url: '/api/demo/village_task_feedback',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageTaskFeedback(id) {
  return request({
    url: `/api/demo/village_task_feedback/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
