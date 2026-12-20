import request, { toPageData } from '@/utils/request'

// 村民议议案接口：village_motion（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageMotionList(params) {
  return request({
    url: '/api/demo/village_motion/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageMotion(params) {
  return request({
    url: '/api/demo/village_motion/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageMotionDetail(id) {
  return request({
    url: `/api/demo/village_motion/${id}`,
    method: 'get'
  })
}
export function createVillageMotion(data) {
  return request({
    url: '/api/demo/village_motion',
    method: 'post',
    data
  })
}
export function updateVillageMotion(id, data) {
  return request({
    url: '/api/demo/village_motion',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageMotion(id) {
  return request({
    url: `/api/demo/village_motion/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
