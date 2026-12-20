import request, { toPageData } from '@/utils/request'

// 办事申报材料接口：village_service_material（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageServiceMaterialList(params) {
  return request({
    url: '/api/demo/village_service_material/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageServiceMaterial(params) {
  return request({
    url: '/api/demo/village_service_material/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageServiceMaterialDetail(id) {
  return request({
    url: `/api/demo/village_service_material/${id}`,
    method: 'get'
  })
}
export function createVillageServiceMaterial(data) {
  return request({
    url: '/api/demo/village_service_material',
    method: 'post',
    data
  })
}
export function updateVillageServiceMaterial(id, data) {
  return request({
    url: '/api/demo/village_service_material',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageServiceMaterial(id) {
  return request({
    url: `/api/demo/village_service_material/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
