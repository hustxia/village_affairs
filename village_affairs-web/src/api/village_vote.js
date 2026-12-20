import request, { toPageData } from '@/utils/request'

// 民主表决事项接口：village_vote（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageVoteList(params) {
  return request({
    url: '/api/demo/village_vote/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageVote(params) {
  return request({
    url: '/api/demo/village_vote/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageVoteDetail(id) {
  return request({
    url: `/api/demo/village_vote/${id}`,
    method: 'get'
  })
}
export function createVillageVote(data) {
  return request({
    url: '/api/demo/village_vote',
    method: 'post',
    data
  })
}
export function updateVillageVote(id, data) {
  return request({
    url: '/api/demo/village_vote',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageVote(id) {
  return request({
    url: `/api/demo/village_vote/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
