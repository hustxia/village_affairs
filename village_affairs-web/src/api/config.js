import request, { toPageData } from '@/utils/request'

// 系统配置接口：config（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getConfigList(params) {
  return request({
    url: '/api/demo/config/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportConfig(params) {
  return request({
    url: '/api/demo/config/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getConfigDetail(id) {
  return request({
    url: `/api/demo/config/${id}`,
    method: 'get'
  })
}
export function createConfig(data) {
  return request({
    url: '/api/demo/config',
    method: 'post',
    data
  })
}
export function updateConfig(id, data) {
  return request({
    url: '/api/demo/config',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteConfig(id) {
  return request({
    url: `/api/demo/config/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
