import request, { toPageData } from '@/utils/request'

// 村务档案目录接口：village_archive（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageArchiveList(params) {
  return request({
    url: '/api/demo/village_archive/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageArchive(params) {
  return request({
    url: '/api/demo/village_archive/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageArchiveDetail(id) {
  return request({
    url: `/api/demo/village_archive/${id}`,
    method: 'get'
  })
}
export function createVillageArchive(data) {
  return request({
    url: '/api/demo/village_archive',
    method: 'post',
    data
  })
}
export function updateVillageArchive(id, data) {
  return request({
    url: '/api/demo/village_archive',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageArchive(id) {
  return request({
    url: `/api/demo/village_archive/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
