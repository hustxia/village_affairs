import request, { toPageData } from '@/utils/request'

// 村干考核方案接口：village_assess_plan（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAssessPlanList(params) {
  return request({
    url: '/api/demo/village_assess_plan/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageAssessPlan(params) {
  return request({
    url: '/api/demo/village_assess_plan/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAssessPlanDetail(id) {
  return request({
    url: `/api/demo/village_assess_plan/${id}`,
    method: 'get'
  })
}
export function createVillageAssessPlan(data) {
  return request({
    url: '/api/demo/village_assess_plan',
    method: 'post',
    data
  })
}
export function updateVillageAssessPlan(id, data) {
  return request({
    url: '/api/demo/village_assess_plan',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageAssessPlan(id) {
  return request({
    url: `/api/demo/village_assess_plan/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
