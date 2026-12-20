import request, { toPageData } from '@/utils/request'

// 标签关联接口：tag_ref（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTagRefList(params) {
  return request({
    url: '/api/demo/tag_ref/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportTagRef(params) {
  return request({
    url: '/api/demo/tag_ref/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTagRefDetail(id) {
  return request({
    url: `/api/demo/tag_ref/${id}`,
    method: 'get'
  })
}
export function createTagRef(data) {
  return request({
    url: '/api/demo/tag_ref',
    method: 'post',
    data
  })
}
export function updateTagRef(id, data) {
  return request({
    url: '/api/demo/tag_ref',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTagRef(id) {
  return request({
    url: `/api/demo/tag_ref/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
