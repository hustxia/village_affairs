import request, { toPageData } from '@/utils/request'

// 附件管理接口：attachment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAttachmentList(params) {
  return request({
    url: '/api/demo/attachment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAttachment(params) {
  return request({
    url: '/api/demo/attachment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAttachmentDetail(id) {
  return request({
    url: `/api/demo/attachment/${id}`,
    method: 'get'
  })
}
export function createAttachment(data) {
  return request({
    url: '/api/demo/attachment',
    method: 'post',
    data
  })
}
export function updateAttachment(id, data) {
  return request({
    url: '/api/demo/attachment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAttachment(id) {
  return request({
    url: `/api/demo/attachment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
