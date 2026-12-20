import request, { toPageData } from '@/utils/request'

// 党员组织关系变动接口：village_party_member_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyMemberChangeList(params) {
  return request({
    url: '/api/demo/village_party_member_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillagePartyMemberChangeOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_party_member_change/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillagePartyMemberChange(params) {
  return request({
    url: '/api/demo/village_party_member_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyMemberChangeDetail(id) {
  return request({
    url: `/api/demo/village_party_member_change/${id}`,
    method: 'get'
  })
}
export function createVillagePartyMemberChange(data) {
  return request({
    url: '/api/demo/village_party_member_change',
    method: 'post',
    data
  })
}
export function updateVillagePartyMemberChange(id, data) {
  return request({
    url: '/api/demo/village_party_member_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyMemberChange(id) {
  return request({
    url: `/api/demo/village_party_member_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
