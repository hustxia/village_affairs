import request, { toPageData } from '@/utils/request'

// 帮办代办员管理接口：village_service_agent（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageServiceAgentList(params) {
  return request({
    url: '/api/demo/village_service_agent/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageServiceAgent(params) {
  return request({
    url: '/api/demo/village_service_agent/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageServiceAgentDetail(id) {
  return request({
    url: `/api/demo/village_service_agent/${id}`,
    method: 'get'
  })
}
export function createVillageServiceAgent(data) {
  return request({
    url: '/api/demo/village_service_agent',
    method: 'post',
    data
  })
}
export function updateVillageServiceAgent(id, data) {
  return request({
    url: '/api/demo/village_service_agent',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageServiceAgent(id) {
  return request({
    url: `/api/demo/village_service_agent/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
