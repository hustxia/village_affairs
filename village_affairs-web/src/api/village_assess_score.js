import request, { toPageData } from '@/utils/request'

// 考核打分明细接口：village_assess_score（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAssessScoreList(params) {
  return request({
    url: '/api/demo/village_assess_score/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageAssessScore(params) {
  return request({
    url: '/api/demo/village_assess_score/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAssessScoreDetail(id) {
  return request({
    url: `/api/demo/village_assess_score/${id}`,
    method: 'get'
  })
}
export function createVillageAssessScore(data) {
  return request({
    url: '/api/demo/village_assess_score',
    method: 'post',
    data
  })
}
export function updateVillageAssessScore(id, data) {
  return request({
    url: '/api/demo/village_assess_score',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageAssessScore(id) {
  return request({
    url: `/api/demo/village_assess_score/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
