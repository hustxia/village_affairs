import request, { toPageData } from '@/utils/request'

// 站内消息接口：message（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMessageList(params) {
  return request({
    url: '/api/demo/message/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportMessage(params) {
  return request({
    url: '/api/demo/message/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMessageDetail(id) {
  return request({
    url: `/api/demo/message/${id}`,
    method: 'get'
  })
}
export function createMessage(data) {
  return request({
    url: '/api/demo/message',
    method: 'post',
    data
  })
}
export function updateMessage(id, data) {
  return request({
    url: '/api/demo/message',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMessage(id) {
  return request({
    url: `/api/demo/message/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
