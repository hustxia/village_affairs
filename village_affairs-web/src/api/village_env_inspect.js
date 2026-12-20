import request, { toPageData } from '@/utils/request'

// 人居环境检查接口：village_env_inspect（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageEnvInspectList(params) {
  return request({
    url: '/api/demo/village_env_inspect/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageEnvInspect(params) {
  return request({
    url: '/api/demo/village_env_inspect/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageEnvInspectDetail(id) {
  return request({
    url: `/api/demo/village_env_inspect/${id}`,
    method: 'get'
  })
}
export function createVillageEnvInspect(data) {
  return request({
    url: '/api/demo/village_env_inspect',
    method: 'post',
    data
  })
}
export function updateVillageEnvInspect(id, data) {
  return request({
    url: '/api/demo/village_env_inspect',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageEnvInspect(id) {
  return request({
    url: `/api/demo/village_env_inspect/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
