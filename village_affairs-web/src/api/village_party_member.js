import request, { toPageData } from '@/utils/request'

// 党员档案接口：village_party_member（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyMemberList(params) {
  return request({
    url: '/api/demo/village_party_member/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillagePartyMember(params) {
  return request({
    url: '/api/demo/village_party_member/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyMemberDetail(id) {
  return request({
    url: `/api/demo/village_party_member/${id}`,
    method: 'get'
  })
}
export function createVillagePartyMember(data) {
  return request({
    url: '/api/demo/village_party_member',
    method: 'post',
    data
  })
}
export function updateVillagePartyMember(id, data) {
  return request({
    url: '/api/demo/village_party_member',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyMember(id) {
  return request({
    url: `/api/demo/village_party_member/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
