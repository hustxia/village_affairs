import request, { toPageData } from '@/utils/request'

// 主题党日活动接口：village_party_activity（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyActivityList(params) {
  return request({
    url: '/api/demo/village_party_activity/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillagePartyActivity(params) {
  return request({
    url: '/api/demo/village_party_activity/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyActivityDetail(id) {
  return request({
    url: `/api/demo/village_party_activity/${id}`,
    method: 'get'
  })
}
export function createVillagePartyActivity(data) {
  return request({
    url: '/api/demo/village_party_activity',
    method: 'post',
    data
  })
}
export function updateVillagePartyActivity(id, data) {
  return request({
    url: '/api/demo/village_party_activity',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyActivity(id) {
  return request({
    url: `/api/demo/village_party_activity/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
