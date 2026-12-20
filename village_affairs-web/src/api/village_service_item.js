import request, { toPageData } from '@/utils/request'

// 便民服务事项接口：village_service_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageServiceItemList(params) {
  return request({
    url: '/api/demo/village_service_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageServiceItem(params) {
  return request({
    url: '/api/demo/village_service_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageServiceItemDetail(id) {
  return request({
    url: `/api/demo/village_service_item/${id}`,
    method: 'get'
  })
}
export function createVillageServiceItem(data) {
  return request({
    url: '/api/demo/village_service_item',
    method: 'post',
    data
  })
}
export function updateVillageServiceItem(id, data) {
  return request({
    url: '/api/demo/village_service_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageServiceItem(id) {
  return request({
    url: `/api/demo/village_service_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
