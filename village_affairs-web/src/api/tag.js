import request, { toPageData } from '@/utils/request'

// 标签管理接口：tag（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getTagList(params) {
  return request({
    url: '/api/demo/tag/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportTag(params) {
  return request({
    url: '/api/demo/tag/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getTagDetail(id) {
  return request({
    url: `/api/demo/tag/${id}`,
    method: 'get'
  })
}
export function createTag(data) {
  return request({
    url: '/api/demo/tag',
    method: 'post',
    data
  })
}
export function updateTag(id, data) {
  return request({
    url: '/api/demo/tag',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteTag(id) {
  return request({
    url: `/api/demo/tag/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
