import request, { toPageData } from '@/utils/request'

// 村集体资源性资产接口：village_resource（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageResourceList(params) {
  return request({
    url: '/api/demo/village_resource/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageResource(params) {
  return request({
    url: '/api/demo/village_resource/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageResourceDetail(id) {
  return request({
    url: `/api/demo/village_resource/${id}`,
    method: 'get'
  })
}
export function createVillageResource(data) {
  return request({
    url: '/api/demo/village_resource',
    method: 'post',
    data
  })
}
export function updateVillageResource(id, data) {
  return request({
    url: '/api/demo/village_resource',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageResource(id) {
  return request({
    url: `/api/demo/village_resource/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
