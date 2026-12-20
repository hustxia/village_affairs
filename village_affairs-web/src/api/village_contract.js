import request, { toPageData } from '@/utils/request'

// 集体经济合同接口：village_contract（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageContractList(params) {
  return request({
    url: '/api/demo/village_contract/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageContract(params) {
  return request({
    url: '/api/demo/village_contract/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageContractDetail(id) {
  return request({
    url: `/api/demo/village_contract/${id}`,
    method: 'get'
  })
}
export function createVillageContract(data) {
  return request({
    url: '/api/demo/village_contract',
    method: 'post',
    data
  })
}
export function updateVillageContract(id, data) {
  return request({
    url: '/api/demo/village_contract',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageContract(id) {
  return request({
    url: `/api/demo/village_contract/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
