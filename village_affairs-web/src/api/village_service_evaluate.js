import request, { toPageData } from '@/utils/request'

// 办件评价反馈接口：village_service_evaluate（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageServiceEvaluateList(params) {
  return request({
    url: '/api/demo/village_service_evaluate/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageServiceEvaluateOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_service_evaluate/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageServiceEvaluate(params) {
  return request({
    url: '/api/demo/village_service_evaluate/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageServiceEvaluateDetail(id) {
  return request({
    url: `/api/demo/village_service_evaluate/${id}`,
    method: 'get'
  })
}
export function createVillageServiceEvaluate(data) {
  return request({
    url: '/api/demo/village_service_evaluate',
    method: 'post',
    data
  })
}
export function updateVillageServiceEvaluate(id, data) {
  return request({
    url: '/api/demo/village_service_evaluate',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageServiceEvaluate(id) {
  return request({
    url: `/api/demo/village_service_evaluate/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
