import request, { toPageData } from '@/utils/request'

// 土地流转备案接口：village_land_transfer（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageLandTransferList(params) {
  return request({
    url: '/api/demo/village_land_transfer/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageLandTransfer(params) {
  return request({
    url: '/api/demo/village_land_transfer/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageLandTransferDetail(id) {
  return request({
    url: `/api/demo/village_land_transfer/${id}`,
    method: 'get'
  })
}
export function createVillageLandTransfer(data) {
  return request({
    url: '/api/demo/village_land_transfer',
    method: 'post',
    data
  })
}
export function updateVillageLandTransfer(id, data) {
  return request({
    url: '/api/demo/village_land_transfer',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageLandTransfer(id) {
  return request({
    url: `/api/demo/village_land_transfer/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
