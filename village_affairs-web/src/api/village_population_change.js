import request, { toPageData } from '@/utils/request'

// 人口变动记录接口：village_population_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePopulationChangeList(params) {
  return request({
    url: '/api/demo/village_population_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillagePopulationChange(params) {
  return request({
    url: '/api/demo/village_population_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePopulationChangeDetail(id) {
  return request({
    url: `/api/demo/village_population_change/${id}`,
    method: 'get'
  })
}
export function createVillagePopulationChange(data) {
  return request({
    url: '/api/demo/village_population_change',
    method: 'post',
    data
  })
}
export function updateVillagePopulationChange(id, data) {
  return request({
    url: '/api/demo/village_population_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePopulationChange(id) {
  return request({
    url: `/api/demo/village_population_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
