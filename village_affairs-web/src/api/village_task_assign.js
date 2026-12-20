import request, { toPageData } from '@/utils/request'

// 督办任务分派接口：village_task_assign（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageTaskAssignList(params) {
  return request({
    url: '/api/demo/village_task_assign/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillageTaskAssignOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_task_assign/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillageTaskAssign(params) {
  return request({
    url: '/api/demo/village_task_assign/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageTaskAssignDetail(id) {
  return request({
    url: `/api/demo/village_task_assign/${id}`,
    method: 'get'
  })
}
export function createVillageTaskAssign(data) {
  return request({
    url: '/api/demo/village_task_assign',
    method: 'post',
    data
  })
}
export function updateVillageTaskAssign(id, data) {
  return request({
    url: '/api/demo/village_task_assign',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageTaskAssign(id) {
  return request({
    url: `/api/demo/village_task_assign/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
