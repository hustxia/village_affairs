import request, { toPageData } from '@/utils/request'

// 人民调解员档案接口：village_dispute_mediator（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisputeMediatorList(params) {
  return request({
    url: '/api/demo/village_dispute_mediator/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDisputeMediator(params) {
  return request({
    url: '/api/demo/village_dispute_mediator/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisputeMediatorDetail(id) {
  return request({
    url: `/api/demo/village_dispute_mediator/${id}`,
    method: 'get'
  })
}
export function createVillageDisputeMediator(data) {
  return request({
    url: '/api/demo/village_dispute_mediator',
    method: 'post',
    data
  })
}
export function updateVillageDisputeMediator(id, data) {
  return request({
    url: '/api/demo/village_dispute_mediator',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDisputeMediator(id) {
  return request({
    url: `/api/demo/village_dispute_mediator/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
