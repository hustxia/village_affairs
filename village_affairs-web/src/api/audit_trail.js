import request, { toPageData } from '@/utils/request'

// 审计追踪接口：audit_trail（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAuditTrailList(params) {
  return request({
    url: '/api/demo/audit_trail/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAuditTrail(params) {
  return request({
    url: '/api/demo/audit_trail/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAuditTrailDetail(id) {
  return request({
    url: `/api/demo/audit_trail/${id}`,
    method: 'get'
  })
}
export function createAuditTrail(data) {
  return request({
    url: '/api/demo/audit_trail',
    method: 'post',
    data
  })
}
export function updateAuditTrail(id, data) {
  return request({
    url: '/api/demo/audit_trail',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAuditTrail(id) {
  return request({
    url: `/api/demo/audit_trail/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
