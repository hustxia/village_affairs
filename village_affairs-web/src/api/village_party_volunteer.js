import request, { toPageData } from '@/utils/request'

// 党员志愿服务接口：village_party_volunteer（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillagePartyVolunteerList(params) {
  return request({
    url: '/api/demo/village_party_volunteer/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getVillagePartyVolunteerOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/village_party_volunteer/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportVillagePartyVolunteer(params) {
  return request({
    url: '/api/demo/village_party_volunteer/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillagePartyVolunteerDetail(id) {
  return request({
    url: `/api/demo/village_party_volunteer/${id}`,
    method: 'get'
  })
}
export function createVillagePartyVolunteer(data) {
  return request({
    url: '/api/demo/village_party_volunteer',
    method: 'post',
    data
  })
}
export function updateVillagePartyVolunteer(id, data) {
  return request({
    url: '/api/demo/village_party_volunteer',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillagePartyVolunteer(id) {
  return request({
    url: `/api/demo/village_party_volunteer/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
