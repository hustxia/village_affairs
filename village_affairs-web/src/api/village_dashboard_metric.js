import request, { toPageData } from '@/utils/request'

// 村情大屏指标接口：village_dashboard_metric（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDashboardMetricList(params) {
  return request({
    url: '/api/demo/village_dashboard_metric/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDashboardMetric(params) {
  return request({
    url: '/api/demo/village_dashboard_metric/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDashboardMetricDetail(id) {
  return request({
    url: `/api/demo/village_dashboard_metric/${id}`,
    method: 'get'
  })
}
export function createVillageDashboardMetric(data) {
  return request({
    url: '/api/demo/village_dashboard_metric',
    method: 'post',
    data
  })
}
export function updateVillageDashboardMetric(id, data) {
  return request({
    url: '/api/demo/village_dashboard_metric',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDashboardMetric(id) {
  return request({
    url: `/api/demo/village_dashboard_metric/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
