import request, { toPageData } from '@/utils/request'

// 审批节点接口：approval_node（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getApprovalNodeList(params) {
  return request({
    url: '/api/demo/approval_node/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportApprovalNode(params) {
  return request({
    url: '/api/demo/approval_node/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getApprovalNodeDetail(id) {
  return request({
    url: `/api/demo/approval_node/${id}`,
    method: 'get'
  })
}
export function createApprovalNode(data) {
  return request({
    url: '/api/demo/approval_node',
    method: 'post',
    data
  })
}
export function updateApprovalNode(id, data) {
  return request({
    url: '/api/demo/approval_node',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteApprovalNode(id) {
  return request({
    url: `/api/demo/approval_node/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
