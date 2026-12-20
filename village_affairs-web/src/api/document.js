import request, { toPageData } from '@/utils/request'

// 文档管理接口：document（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDocumentList(params) {
  return request({
    url: '/api/demo/document/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDocument(params) {
  return request({
    url: '/api/demo/document/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDocumentDetail(id) {
  return request({
    url: `/api/demo/document/${id}`,
    method: 'get'
  })
}
export function createDocument(data) {
  return request({
    url: '/api/demo/document',
    method: 'post',
    data
  })
}
export function updateDocument(id, data) {
  return request({
    url: '/api/demo/document',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDocument(id) {
  return request({
    url: `/api/demo/document/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
