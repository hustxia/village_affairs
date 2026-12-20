import request, { toPageData } from '@/utils/request'

// 党员学习记录接口：village_party_learning（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyLearningList(params) {
  return request({
    url: '/api/demo/village_party_learning/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillagePartyLearning(params) {
  return request({
    url: '/api/demo/village_party_learning/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyLearningDetail(id) {
  return request({
    url: `/api/demo/village_party_learning/${id}`,
    method: 'get'
  })
}
export function createVillagePartyLearning(data) {
  return request({
    url: '/api/demo/village_party_learning',
    method: 'post',
    data
  })
}
export function updateVillagePartyLearning(id, data) {
  return request({
    url: '/api/demo/village_party_learning',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyLearning(id) {
  return request({
    url: `/api/demo/village_party_learning/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
