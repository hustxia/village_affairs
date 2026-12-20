import request, { toPageData } from '@/utils/request'

// 村级年度财务预算接口：village_fund_budget（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageFundBudgetList(params) {
  return request({
    url: '/api/demo/village_fund_budget/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageFundBudget(params) {
  return request({
    url: '/api/demo/village_fund_budget/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageFundBudgetDetail(id) {
  return request({
    url: `/api/demo/village_fund_budget/${id}`,
    method: 'get'
  })
}
export function createVillageFundBudget(data) {
  return request({
    url: '/api/demo/village_fund_budget',
    method: 'post',
    data
  })
}
export function updateVillageFundBudget(id, data) {
  return request({
    url: '/api/demo/village_fund_budget',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageFundBudget(id) {
  return request({
    url: `/api/demo/village_fund_budget/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
