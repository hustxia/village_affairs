import request, { toPageData } from '@/utils/request'

// 公开信息附件接口：village_disclosure_file（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageDisclosureFileList(params) {
  return request({
    url: '/api/demo/village_disclosure_file/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageDisclosureFile(params) {
  return request({
    url: '/api/demo/village_disclosure_file/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageDisclosureFileDetail(id) {
  return request({
    url: `/api/demo/village_disclosure_file/${id}`,
    method: 'get'
  })
}
export function createVillageDisclosureFile(data) {
  return request({
    url: '/api/demo/village_disclosure_file',
    method: 'post',
    data
  })
}
export function updateVillageDisclosureFile(id, data) {
  return request({
    url: '/api/demo/village_disclosure_file',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageDisclosureFile(id) {
  return request({
    url: `/api/demo/village_disclosure_file/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
