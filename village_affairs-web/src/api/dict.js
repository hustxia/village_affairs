import request, { toPageData } from '@/utils/request'

// 数据字典接口：dict（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDictList(params) {
  return request({
    url: '/api/demo/dict/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDict(params) {
  return request({
    url: '/api/demo/dict/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDictDetail(id) {
  return request({
    url: `/api/demo/dict/${id}`,
    method: 'get'
  })
}
export function createDict(data) {
  return request({
    url: '/api/demo/dict',
    method: 'post',
    data
  })
}
export function updateDict(id, data) {
  return request({
    url: '/api/demo/dict',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDict(id) {
  return request({
    url: `/api/demo/dict/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
