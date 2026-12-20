import request, { toPageData } from '@/utils/request'

// 大屏数据快照接口：village_dashboard_snapshot（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDashboardSnapshotList(params) {
  return request({
    url: '/api/demo/village_dashboard_snapshot/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageDashboardSnapshotOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_dashboard_snapshot/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageDashboardSnapshot(params) {
  return request({
    url: '/api/demo/village_dashboard_snapshot/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDashboardSnapshotDetail(id) {
  return request({
    url: `/api/demo/village_dashboard_snapshot/${id}`,
    method: 'get'
  })
}
export function createVillageDashboardSnapshot(data) {
  return request({
    url: '/api/demo/village_dashboard_snapshot',
    method: 'post',
    data
  })
}
export function updateVillageDashboardSnapshot(id, data) {
  return request({
    url: '/api/demo/village_dashboard_snapshot',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDashboardSnapshot(id) {
  return request({
    url: `/api/demo/village_dashboard_snapshot/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
