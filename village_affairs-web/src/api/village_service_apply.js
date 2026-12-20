import request, { toPageData } from '@/utils/request'

// 便民办事申请接口：village_service_apply（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageServiceApplyList(params) {
  return request({
    url: '/api/demo/village_service_apply/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageServiceApplyOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_service_apply/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageServiceApply(params) {
  return request({
    url: '/api/demo/village_service_apply/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageServiceApplyDetail(id) {
  return request({
    url: `/api/demo/village_service_apply/${id}`,
    method: 'get'
  })
}
export function createVillageServiceApply(data) {
  return request({
    url: '/api/demo/village_service_apply',
    method: 'post',
    data
  })
}
export function updateVillageServiceApply(id, data) {
  return request({
    url: '/api/demo/village_service_apply',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageServiceApply(id) {
  return request({
    url: `/api/demo/village_service_apply/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
