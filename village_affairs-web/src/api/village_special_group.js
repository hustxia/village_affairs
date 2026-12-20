import request, { toPageData } from '@/utils/request'

// 特殊群体台账接口：village_special_group（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageSpecialGroupList(params) {
  return request({
    url: '/api/demo/village_special_group/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageSpecialGroup(params) {
  return request({
    url: '/api/demo/village_special_group/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageSpecialGroupDetail(id) {
  return request({
    url: `/api/demo/village_special_group/${id}`,
    method: 'get'
  })
}
export function createVillageSpecialGroup(data) {
  return request({
    url: '/api/demo/village_special_group',
    method: 'post',
    data
  })
}
export function updateVillageSpecialGroup(id, data) {
  return request({
    url: '/api/demo/village_special_group',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageSpecialGroup(id) {
  return request({
    url: `/api/demo/village_special_group/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
