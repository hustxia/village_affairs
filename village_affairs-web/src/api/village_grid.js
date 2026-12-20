import request, { toPageData } from '@/utils/request'

// 治理网格接口：village_grid（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageGridList(params) {
  return request({
    url: '/api/demo/village_grid/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageGrid(params) {
  return request({
    url: '/api/demo/village_grid/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageGridDetail(id) {
  return request({
    url: `/api/demo/village_grid/${id}`,
    method: 'get'
  })
}
export function createVillageGrid(data) {
  return request({
    url: '/api/demo/village_grid',
    method: 'post',
    data
  })
}
export function updateVillageGrid(id, data) {
  return request({
    url: '/api/demo/village_grid',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageGrid(id) {
  return request({
    url: `/api/demo/village_grid/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
