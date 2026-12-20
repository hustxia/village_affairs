import request, { toPageData } from '@/utils/request'

// 民情走访记录接口：village_mood_visit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageMoodVisitList(params) {
  return request({
    url: '/api/demo/village_mood_visit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageMoodVisit(params) {
  return request({
    url: '/api/demo/village_mood_visit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageMoodVisitDetail(id) {
  return request({
    url: `/api/demo/village_mood_visit/${id}`,
    method: 'get'
  })
}
export function createVillageMoodVisit(data) {
  return request({
    url: '/api/demo/village_mood_visit',
    method: 'post',
    data
  })
}
export function updateVillageMoodVisit(id, data) {
  return request({
    url: '/api/demo/village_mood_visit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageMoodVisit(id) {
  return request({
    url: `/api/demo/village_mood_visit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
