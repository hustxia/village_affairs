import request, { toPageData } from '@/utils/request'

// 操作日志接口：operation_log（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getOperationLogList(params) {
  return request({
    url: '/api/demo/operation_log/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportOperationLog(params) {
  return request({
    url: '/api/demo/operation_log/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getOperationLogDetail(id) {
  return request({
    url: `/api/demo/operation_log/${id}`,
    method: 'get'
  })
}
export function createOperationLog(data) {
  return request({
    url: '/api/demo/operation_log',
    method: 'post',
    data
  })
}
export function updateOperationLog(id, data) {
  return request({
    url: '/api/demo/operation_log',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteOperationLog(id) {
  return request({
    url: `/api/demo/operation_log/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
