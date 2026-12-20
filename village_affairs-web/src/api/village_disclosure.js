import request, { toPageData } from '@/utils/request'

// 三务公开信息接口：village_disclosure（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisclosureList(params) {
  return request({
    url: '/api/demo/village_disclosure/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDisclosure(params) {
  return request({
    url: '/api/demo/village_disclosure/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisclosureDetail(id) {
  return request({
    url: `/api/demo/village_disclosure/${id}`,
    method: 'get'
  })
}
export function createVillageDisclosure(data) {
  return request({
    url: '/api/demo/village_disclosure',
    method: 'post',
    data
  })
}
export function updateVillageDisclosure(id, data) {
  return request({
    url: '/api/demo/village_disclosure',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDisclosure(id) {
  return request({
    url: `/api/demo/village_disclosure/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
