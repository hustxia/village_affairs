import request, { toPageData } from '@/utils/request'

// 通知公告接口：notice（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getNoticeList(params) {
  return request({
    url: '/api/demo/notice/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportNotice(params) {
  return request({
    url: '/api/demo/notice/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getNoticeDetail(id) {
  return request({
    url: `/api/demo/notice/${id}`,
    method: 'get'
  })
}
export function createNotice(data) {
  return request({
    url: '/api/demo/notice',
    method: 'post',
    data
  })
}
export function updateNotice(id, data) {
  return request({
    url: '/api/demo/notice',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteNotice(id) {
  return request({
    url: `/api/demo/notice/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
