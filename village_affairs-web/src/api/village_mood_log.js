import request, { toPageData } from '@/utils/request'

// 民情日志记录接口：village_mood_log（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageMoodLogList(params) {
  return request({
    url: '/api/demo/village_mood_log/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageMoodLog(params) {
  return request({
    url: '/api/demo/village_mood_log/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageMoodLogDetail(id) {
  return request({
    url: `/api/demo/village_mood_log/${id}`,
    method: 'get'
  })
}
export function createVillageMoodLog(data) {
  return request({
    url: '/api/demo/village_mood_log',
    method: 'post',
    data
  })
}
export function updateVillageMoodLog(id, data) {
  return request({
    url: '/api/demo/village_mood_log',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageMoodLog(id) {
  return request({
    url: `/api/demo/village_mood_log/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
