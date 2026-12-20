import request, { toPageData } from '@/utils/request'

// 审批单接口：approval（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getApprovalList(params) {
  return request({
    url: '/api/demo/approval/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportApproval(params) {
  return request({
    url: '/api/demo/approval/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getApprovalDetail(id) {
  return request({
    url: `/api/demo/approval/${id}`,
    method: 'get'
  })
}
export function createApproval(data) {
  return request({
    url: '/api/demo/approval',
    method: 'post',
    data
  })
}
export function updateApproval(id, data) {
  return request({
    url: '/api/demo/approval',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteApproval(id) {
  return request({
    url: `/api/demo/approval/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
