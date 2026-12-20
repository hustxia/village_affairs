import request, { toPageData } from '@/utils/request'

// 资产变动登记接口：village_asset_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAssetChangeList(params) {
  return request({
    url: '/api/demo/village_asset_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageAssetChange(params) {
  return request({
    url: '/api/demo/village_asset_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAssetChangeDetail(id) {
  return request({
    url: `/api/demo/village_asset_change/${id}`,
    method: 'get'
  })
}
export function createVillageAssetChange(data) {
  return request({
    url: '/api/demo/village_asset_change',
    method: 'post',
    data
  })
}
export function updateVillageAssetChange(id, data) {
  return request({
    url: '/api/demo/village_asset_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageAssetChange(id) {
  return request({
    url: `/api/demo/village_asset_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
