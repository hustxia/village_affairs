import request, { toPageData } from '@/utils/request'

// 村务通知公告接口：village_notice（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageNoticeList(params) {
  return request({
    url: '/api/demo/village_notice/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageNotice(params) {
  return request({
    url: '/api/demo/village_notice/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageNoticeDetail(id) {
  return request({
    url: `/api/demo/village_notice/${id}`,
    method: 'get'
  })
}
export function createVillageNotice(data) {
  return request({
    url: '/api/demo/village_notice',
    method: 'post',
    data
  })
}
export function updateVillageNotice(id, data) {
  return request({
    url: '/api/demo/village_notice',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageNotice(id) {
  return request({
    url: `/api/demo/village_notice/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
