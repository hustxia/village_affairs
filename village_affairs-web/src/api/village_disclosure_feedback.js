import request, { toPageData } from '@/utils/request'

// 公开意见反馈接口：village_disclosure_feedback（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisclosureFeedbackList(params) {
  return request({
    url: '/api/demo/village_disclosure_feedback/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageDisclosureFeedbackOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_disclosure_feedback/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageDisclosureFeedback(params) {
  return request({
    url: '/api/demo/village_disclosure_feedback/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisclosureFeedbackDetail(id) {
  return request({
    url: `/api/demo/village_disclosure_feedback/${id}`,
    method: 'get'
  })
}
export function createVillageDisclosureFeedback(data) {
  return request({
    url: '/api/demo/village_disclosure_feedback',
    method: 'post',
    data
  })
}
export function updateVillageDisclosureFeedback(id, data) {
  return request({
    url: '/api/demo/village_disclosure_feedback',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDisclosureFeedback(id) {
  return request({
    url: `/api/demo/village_disclosure_feedback/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
