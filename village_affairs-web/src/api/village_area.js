import request, { toPageData } from '@/utils/request'

// 村组区划接口：village_area（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAreaList(params) {
  return request({
    url: '/api/demo/village_area/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageArea(params) {
  return request({
    url: '/api/demo/village_area/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAreaDetail(id) {
  return request({
    url: `/api/demo/village_area/${id}`,
    method: 'get'
  })
}
export function createVillageArea(data) {
  return request({
    url: '/api/demo/village_area',
    method: 'post',
    data
  })
}
export function updateVillageArea(id, data) {
  return request({
    url: '/api/demo/village_area',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageArea(id) {
  return request({
    url: `/api/demo/village_area/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
