import request, { toPageData } from '@/utils/request'

// 土地承包合同接口：village_land_contract（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageLandContractList(params) {
  return request({
    url: '/api/demo/village_land_contract/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageLandContract(params) {
  return request({
    url: '/api/demo/village_land_contract/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageLandContractDetail(id) {
  return request({
    url: `/api/demo/village_land_contract/${id}`,
    method: 'get'
  })
}
export function createVillageLandContract(data) {
  return request({
    url: '/api/demo/village_land_contract',
    method: 'post',
    data
  })
}
export function updateVillageLandContract(id, data) {
  return request({
    url: '/api/demo/village_land_contract',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageLandContract(id) {
  return request({
    url: `/api/demo/village_land_contract/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
