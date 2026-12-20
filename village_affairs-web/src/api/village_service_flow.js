import request, { toPageData } from '@/utils/request'

// 办事办理环节接口：village_service_flow（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageServiceFlowList(params) {
  return request({
    url: '/api/demo/village_service_flow/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageServiceFlow(params) {
  return request({
    url: '/api/demo/village_service_flow/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageServiceFlowDetail(id) {
  return request({
    url: `/api/demo/village_service_flow/${id}`,
    method: 'get'
  })
}
export function createVillageServiceFlow(data) {
  return request({
    url: '/api/demo/village_service_flow',
    method: 'post',
    data
  })
}
export function updateVillageServiceFlow(id, data) {
  return request({
    url: '/api/demo/village_service_flow',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageServiceFlow(id) {
  return request({
    url: `/api/demo/village_service_flow/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
