import request, { toPageData } from '@/utils/request'

// 考核结果汇总接口：village_assess_result（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAssessResultList(params) {
  return request({
    url: '/api/demo/village_assess_result/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageAssessResult(params) {
  return request({
    url: '/api/demo/village_assess_result/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAssessResultDetail(id) {
  return request({
    url: `/api/demo/village_assess_result/${id}`,
    method: 'get'
  })
}
export function createVillageAssessResult(data) {
  return request({
    url: '/api/demo/village_assess_result',
    method: 'post',
    data
  })
}
export function updateVillageAssessResult(id, data) {
  return request({
    url: '/api/demo/village_assess_result',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageAssessResult(id) {
  return request({
    url: `/api/demo/village_assess_result/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
