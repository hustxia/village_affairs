import request, { toPageData } from '@/utils/request'

// 村民代表会议接口：village_meeting（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageMeetingList(params) {
  return request({
    url: '/api/demo/village_meeting/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageMeeting(params) {
  return request({
    url: '/api/demo/village_meeting/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageMeetingDetail(id) {
  return request({
    url: `/api/demo/village_meeting/${id}`,
    method: 'get'
  })
}
export function createVillageMeeting(data) {
  return request({
    url: '/api/demo/village_meeting',
    method: 'post',
    data
  })
}
export function updateVillageMeeting(id, data) {
  return request({
    url: '/api/demo/village_meeting',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageMeeting(id) {
  return request({
    url: `/api/demo/village_meeting/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
