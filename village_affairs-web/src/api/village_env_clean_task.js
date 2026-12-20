import request, { toPageData } from '@/utils/request'

// 保洁清运任务接口：village_env_clean_task（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageEnvCleanTaskList(params) {
  return request({
    url: '/api/demo/village_env_clean_task/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageEnvCleanTask(params) {
  return request({
    url: '/api/demo/village_env_clean_task/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageEnvCleanTaskDetail(id) {
  return request({
    url: `/api/demo/village_env_clean_task/${id}`,
    method: 'get'
  })
}
export function createVillageEnvCleanTask(data) {
  return request({
    url: '/api/demo/village_env_clean_task',
    method: 'post',
    data
  })
}
export function updateVillageEnvCleanTask(id, data) {
  return request({
    url: '/api/demo/village_env_clean_task',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageEnvCleanTask(id) {
  return request({
    url: `/api/demo/village_env_clean_task/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
