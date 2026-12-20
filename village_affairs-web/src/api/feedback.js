import request, { toPageData } from '@/utils/request'

// 意见反馈接口：feedback（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getFeedbackList(params) {
  return request({
    url: '/api/demo/feedback/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getFeedbackOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/feedback/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportFeedback(params) {
  return request({
    url: '/api/demo/feedback/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getFeedbackDetail(id) {
  return request({
    url: `/api/demo/feedback/${id}`,
    method: 'get'
  })
}
export function createFeedback(data) {
  return request({
    url: '/api/demo/feedback',
    method: 'post',
    data
  })
}
export function updateFeedback(id, data) {
  return request({
    url: '/api/demo/feedback',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteFeedback(id) {
  return request({
    url: `/api/demo/feedback/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
