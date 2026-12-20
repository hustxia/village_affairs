import request, { toPageData } from '@/utils/request'

// 村集体资金账户接口：village_fund_account（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageFundAccountList(params) {
  return request({
    url: '/api/demo/village_fund_account/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageFundAccount(params) {
  return request({
    url: '/api/demo/village_fund_account/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageFundAccountDetail(id) {
  return request({
    url: `/api/demo/village_fund_account/${id}`,
    method: 'get'
  })
}
export function createVillageFundAccount(data) {
  return request({
    url: '/api/demo/village_fund_account',
    method: 'post',
    data
  })
}
export function updateVillageFundAccount(id, data) {
  return request({
    url: '/api/demo/village_fund_account',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageFundAccount(id) {
  return request({
    url: `/api/demo/village_fund_account/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
