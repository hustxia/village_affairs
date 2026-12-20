import request, { toPageData } from '@/utils/request'

// 环境问题工单接口：village_env_issue（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageEnvIssueList(params) {
  return request({
    url: '/api/demo/village_env_issue/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageEnvIssue(params) {
  return request({
    url: '/api/demo/village_env_issue/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageEnvIssueDetail(id) {
  return request({
    url: `/api/demo/village_env_issue/${id}`,
    method: 'get'
  })
}
export function createVillageEnvIssue(data) {
  return request({
    url: '/api/demo/village_env_issue',
    method: 'post',
    data
  })
}
export function updateVillageEnvIssue(id, data) {
  return request({
    url: '/api/demo/village_env_issue',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageEnvIssue(id) {
  return request({
    url: `/api/demo/village_env_issue/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
