import request, { toPageData } from '@/utils/request'

// 档案借阅登记接口：village_archive_borrow（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageArchiveBorrowList(params) {
  return request({
    url: '/api/demo/village_archive_borrow/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageArchiveBorrow(params) {
  return request({
    url: '/api/demo/village_archive_borrow/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageArchiveBorrowDetail(id) {
  return request({
    url: `/api/demo/village_archive_borrow/${id}`,
    method: 'get'
  })
}
export function createVillageArchiveBorrow(data) {
  return request({
    url: '/api/demo/village_archive_borrow',
    method: 'post',
    data
  })
}
export function updateVillageArchiveBorrow(id, data) {
  return request({
    url: '/api/demo/village_archive_borrow',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageArchiveBorrow(id) {
  return request({
    url: `/api/demo/village_archive_borrow/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
