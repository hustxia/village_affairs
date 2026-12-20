import request, { toPageData } from '@/utils/request'

// 家庭成员关系接口：village_resident_relation（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageResidentRelationList(params) {
  return request({
    url: '/api/demo/village_resident_relation/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageResidentRelation(params) {
  return request({
    url: '/api/demo/village_resident_relation/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageResidentRelationDetail(id) {
  return request({
    url: `/api/demo/village_resident_relation/${id}`,
    method: 'get'
  })
}
export function createVillageResidentRelation(data) {
  return request({
    url: '/api/demo/village_resident_relation',
    method: 'post',
    data
  })
}
export function updateVillageResidentRelation(id, data) {
  return request({
    url: '/api/demo/village_resident_relation',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageResidentRelation(id) {
  return request({
    url: `/api/demo/village_resident_relation/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
