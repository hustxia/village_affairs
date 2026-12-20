import request, { toPageData } from '@/utils/request'

// 党费缴纳记录接口：village_party_fee（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyFeeList(params) {
  return request({
    url: '/api/demo/village_party_fee/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillagePartyFeeOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_party_fee/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillagePartyFee(params) {
  return request({
    url: '/api/demo/village_party_fee/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyFeeDetail(id) {
  return request({
    url: `/api/demo/village_party_fee/${id}`,
    method: 'get'
  })
}
export function createVillagePartyFee(data) {
  return request({
    url: '/api/demo/village_party_fee',
    method: 'post',
    data
  })
}
export function updateVillagePartyFee(id, data) {
  return request({
    url: '/api/demo/village_party_fee',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyFee(id) {
  return request({
    url: `/api/demo/village_party_fee/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
