import request, { toPageData } from '@/utils/request'

// 档案附件清单接口：village_archive_file（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageArchiveFileList(params) {
  return request({
    url: '/api/demo/village_archive_file/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageArchiveFile(params) {
  return request({
    url: '/api/demo/village_archive_file/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageArchiveFileDetail(id) {
  return request({
    url: `/api/demo/village_archive_file/${id}`,
    method: 'get'
  })
}
export function createVillageArchiveFile(data) {
  return request({
    url: '/api/demo/village_archive_file',
    method: 'post',
    data
  })
}
export function updateVillageArchiveFile(id, data) {
  return request({
    url: '/api/demo/village_archive_file',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageArchiveFile(id) {
  return request({
    url: `/api/demo/village_archive_file/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
