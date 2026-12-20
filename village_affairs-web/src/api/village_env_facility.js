import request, { toPageData } from '@/utils/request'

// 环卫设施台账接口：village_env_facility（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageEnvFacilityList(params) {
  return request({
    url: '/api/demo/village_env_facility/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageEnvFacility(params) {
  return request({
    url: '/api/demo/village_env_facility/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageEnvFacilityDetail(id) {
  return request({
    url: `/api/demo/village_env_facility/${id}`,
    method: 'get'
  })
}
export function createVillageEnvFacility(data) {
  return request({
    url: '/api/demo/village_env_facility',
    method: 'post',
    data
  })
}
export function updateVillageEnvFacility(id, data) {
  return request({
    url: '/api/demo/village_env_facility',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageEnvFacility(id) {
  return request({
    url: `/api/demo/village_env_facility/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
