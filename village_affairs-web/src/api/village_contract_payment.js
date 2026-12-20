import request, { toPageData } from '@/utils/request'

// 合同款项收付接口：village_contract_payment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageContractPaymentList(params) {
  return request({
    url: '/api/demo/village_contract_payment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageContractPayment(params) {
  return request({
    url: '/api/demo/village_contract_payment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageContractPaymentDetail(id) {
  return request({
    url: `/api/demo/village_contract_payment/${id}`,
    method: 'get'
  })
}
export function createVillageContractPayment(data) {
  return request({
    url: '/api/demo/village_contract_payment',
    method: 'post',
    data
  })
}
export function updateVillageContractPayment(id, data) {
  return request({
    url: '/api/demo/village_contract_payment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageContractPayment(id) {
  return request({
    url: `/api/demo/village_contract_payment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
