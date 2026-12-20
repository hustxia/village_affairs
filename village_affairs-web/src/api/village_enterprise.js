import request, { toPageData } from '@/utils/request'

// 村集体经营主体接口：village_enterprise（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageEnterpriseList(params) {
  return request({
    url: '/api/demo/village_enterprise/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageEnterprise(params) {
  return request({
    url: '/api/demo/village_enterprise/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageEnterpriseDetail(id) {
  return request({
    url: `/api/demo/village_enterprise/${id}`,
    method: 'get'
  })
}
export function createVillageEnterprise(data) {
  return request({
    url: '/api/demo/village_enterprise',
    method: 'post',
    data
  })
}
export function updateVillageEnterprise(id, data) {
  return request({
    url: '/api/demo/village_enterprise',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageEnterprise(id) {
  return request({
    url: `/api/demo/village_enterprise/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
