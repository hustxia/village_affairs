import request, { toPageData } from '@/utils/request'

// 督办考核评分接口：village_task_score（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageTaskScoreList(params) {
  return request({
    url: '/api/demo/village_task_score/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageTaskScoreOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_task_score/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageTaskScore(params) {
  return request({
    url: '/api/demo/village_task_score/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageTaskScoreDetail(id) {
  return request({
    url: `/api/demo/village_task_score/${id}`,
    method: 'get'
  })
}
export function createVillageTaskScore(data) {
  return request({
    url: '/api/demo/village_task_score',
    method: 'post',
    data
  })
}
export function updateVillageTaskScore(id, data) {
  return request({
    url: '/api/demo/village_task_score',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageTaskScore(id) {
  return request({
    url: `/api/demo/village_task_score/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
