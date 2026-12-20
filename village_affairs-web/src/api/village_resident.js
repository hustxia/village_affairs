import request, { toPageData } from '@/utils/request'

// 村民人口档案接口：village_resident（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageResidentList(params) {
  return request({
    url: '/api/demo/village_resident/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageResident(params) {
  return request({
    url: '/api/demo/village_resident/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageResidentDetail(id) {
  return request({
    url: `/api/demo/village_resident/${id}`,
    method: 'get'
  })
}
export function createVillageResident(data) {
  return request({
    url: '/api/demo/village_resident',
    method: 'post',
    data
  })
}
export function updateVillageResident(id, data) {
  return request({
    url: '/api/demo/village_resident',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageResident(id) {
  return request({
    url: `/api/demo/village_resident/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
