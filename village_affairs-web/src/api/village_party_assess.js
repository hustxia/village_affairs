import request, { toPageData } from '@/utils/request'

// 党员民主评议接口：village_party_assess（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyAssessList(params) {
  return request({
    url: '/api/demo/village_party_assess/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillagePartyAssessOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_party_assess/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillagePartyAssess(params) {
  return request({
    url: '/api/demo/village_party_assess/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyAssessDetail(id) {
  return request({
    url: `/api/demo/village_party_assess/${id}`,
    method: 'get'
  })
}
export function createVillagePartyAssess(data) {
  return request({
    url: '/api/demo/village_party_assess',
    method: 'post',
    data
  })
}
export function updateVillagePartyAssess(id, data) {
  return request({
    url: '/api/demo/village_party_assess',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyAssess(id) {
  return request({
    url: `/api/demo/village_party_assess/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
