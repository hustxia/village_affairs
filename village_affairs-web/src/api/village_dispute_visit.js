import request, { toPageData } from '@/utils/request'

// 调解结案回访接口：village_dispute_visit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisputeVisitList(params) {
  return request({
    url: '/api/demo/village_dispute_visit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDisputeVisit(params) {
  return request({
    url: '/api/demo/village_dispute_visit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisputeVisitDetail(id) {
  return request({
    url: `/api/demo/village_dispute_visit/${id}`,
    method: 'get'
  })
}
export function createVillageDisputeVisit(data) {
  return request({
    url: '/api/demo/village_dispute_visit',
    method: 'post',
    data
  })
}
export function updateVillageDisputeVisit(id, data) {
  return request({
    url: '/api/demo/village_dispute_visit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDisputeVisit(id) {
  return request({
    url: `/api/demo/village_dispute_visit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
