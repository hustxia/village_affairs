import request, { toPageData } from '@/utils/request'

// 村党组织接口：village_party_org（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyOrgList(params) {
  return request({
    url: '/api/demo/village_party_org/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillagePartyOrg(params) {
  return request({
    url: '/api/demo/village_party_org/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyOrgDetail(id) {
  return request({
    url: `/api/demo/village_party_org/${id}`,
    method: 'get'
  })
}
export function createVillagePartyOrg(data) {
  return request({
    url: '/api/demo/village_party_org',
    method: 'post',
    data
  })
}
export function updateVillagePartyOrg(id, data) {
  return request({
    url: '/api/demo/village_party_org',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyOrg(id) {
  return request({
    url: `/api/demo/village_party_org/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
