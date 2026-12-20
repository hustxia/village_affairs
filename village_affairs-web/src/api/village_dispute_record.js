import request, { toPageData } from '@/utils/request'

// 纠纷调解记录接口：village_dispute_record（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisputeRecordList(params) {
  return request({
    url: '/api/demo/village_dispute_record/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDisputeRecord(params) {
  return request({
    url: '/api/demo/village_dispute_record/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisputeRecordDetail(id) {
  return request({
    url: `/api/demo/village_dispute_record/${id}`,
    method: 'get'
  })
}
export function createVillageDisputeRecord(data) {
  return request({
    url: '/api/demo/village_dispute_record',
    method: 'post',
    data
  })
}
export function updateVillageDisputeRecord(id, data) {
  return request({
    url: '/api/demo/village_dispute_record',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDisputeRecord(id) {
  return request({
    url: `/api/demo/village_dispute_record/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
