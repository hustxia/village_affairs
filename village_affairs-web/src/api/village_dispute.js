import request, { toPageData } from '@/utils/request'

// 矛盾纠纷案件接口：village_dispute（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisputeList(params) {
  return request({
    url: '/api/demo/village_dispute/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDispute(params) {
  return request({
    url: '/api/demo/village_dispute/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisputeDetail(id) {
  return request({
    url: `/api/demo/village_dispute/${id}`,
    method: 'get'
  })
}
export function createVillageDispute(data) {
  return request({
    url: '/api/demo/village_dispute',
    method: 'post',
    data
  })
}
export function updateVillageDispute(id, data) {
  return request({
    url: '/api/demo/village_dispute',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDispute(id) {
  return request({
    url: `/api/demo/village_dispute/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
