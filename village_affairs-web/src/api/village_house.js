import request, { toPageData } from '@/utils/request'

// 农村房屋台账接口：village_house（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageHouseList(params) {
  return request({
    url: '/api/demo/village_house/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageHouse(params) {
  return request({
    url: '/api/demo/village_house/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageHouseDetail(id) {
  return request({
    url: `/api/demo/village_house/${id}`,
    method: 'get'
  })
}
export function createVillageHouse(data) {
  return request({
    url: '/api/demo/village_house',
    method: 'post',
    data
  })
}
export function updateVillageHouse(id, data) {
  return request({
    url: '/api/demo/village_house',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageHouse(id) {
  return request({
    url: `/api/demo/village_house/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
