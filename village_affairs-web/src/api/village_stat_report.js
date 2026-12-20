import request, { toPageData } from '@/utils/request'

// 村务统计报表接口：village_stat_report（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageStatReportList(params) {
  return request({
    url: '/api/demo/village_stat_report/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageStatReport(params) {
  return request({
    url: '/api/demo/village_stat_report/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageStatReportDetail(id) {
  return request({
    url: `/api/demo/village_stat_report/${id}`,
    method: 'get'
  })
}
export function createVillageStatReport(data) {
  return request({
    url: '/api/demo/village_stat_report',
    method: 'post',
    data
  })
}
export function updateVillageStatReport(id, data) {
  return request({
    url: '/api/demo/village_stat_report',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageStatReport(id) {
  return request({
    url: `/api/demo/village_stat_report/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
