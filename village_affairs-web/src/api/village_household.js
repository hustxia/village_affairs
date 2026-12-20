import request, { toPageData } from '@/utils/request'

// 户籍户档案接口：village_household（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageHouseholdList(params) {
  return request({
    url: '/api/demo/village_household/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageHousehold(params) {
  return request({
    url: '/api/demo/village_household/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageHouseholdDetail(id) {
  return request({
    url: `/api/demo/village_household/${id}`,
    method: 'get'
  })
}
export function createVillageHousehold(data) {
  return request({
    url: '/api/demo/village_household',
    method: 'post',
    data
  })
}
export function updateVillageHousehold(id, data) {
  return request({
    url: '/api/demo/village_household',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageHousehold(id) {
  return request({
    url: `/api/demo/village_household/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
