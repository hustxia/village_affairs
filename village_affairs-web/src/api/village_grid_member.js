import request, { toPageData } from '@/utils/request'

// 网格员管理接口：village_grid_member（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageGridMemberList(params) {
  return request({
    url: '/api/demo/village_grid_member/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageGridMember(params) {
  return request({
    url: '/api/demo/village_grid_member/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageGridMemberDetail(id) {
  return request({
    url: `/api/demo/village_grid_member/${id}`,
    method: 'get'
  })
}
export function createVillageGridMember(data) {
  return request({
    url: '/api/demo/village_grid_member',
    method: 'post',
    data
  })
}
export function updateVillageGridMember(id, data) {
  return request({
    url: '/api/demo/village_grid_member',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageGridMember(id) {
  return request({
    url: `/api/demo/village_grid_member/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
