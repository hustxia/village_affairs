import request, { toPageData } from '@/utils/request'

// 资金收支流水接口：village_fund_transaction（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageFundTransactionList(params) {
  return request({
    url: '/api/demo/village_fund_transaction/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageFundTransaction(params) {
  return request({
    url: '/api/demo/village_fund_transaction/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageFundTransactionDetail(id) {
  return request({
    url: `/api/demo/village_fund_transaction/${id}`,
    method: 'get'
  })
}
export function createVillageFundTransaction(data) {
  return request({
    url: '/api/demo/village_fund_transaction',
    method: 'post',
    data
  })
}
export function updateVillageFundTransaction(id, data) {
  return request({
    url: '/api/demo/village_fund_transaction',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageFundTransaction(id) {
  return request({
    url: `/api/demo/village_fund_transaction/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
