import request, { toPageData } from '@/utils/request'

// 网格事件上报接口：village_grid_event（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageGridEventList(params) {
  return request({
    url: '/api/demo/village_grid_event/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageGridEvent(params) {
  return request({
    url: '/api/demo/village_grid_event/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageGridEventDetail(id) {
  return request({
    url: `/api/demo/village_grid_event/${id}`,
    method: 'get'
  })
}
export function createVillageGridEvent(data) {
  return request({
    url: '/api/demo/village_grid_event',
    method: 'post',
    data
  })
}
export function updateVillageGridEvent(id, data) {
  return request({
    url: '/api/demo/village_grid_event',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageGridEvent(id) {
  return request({
    url: `/api/demo/village_grid_event/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
