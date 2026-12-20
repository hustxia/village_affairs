import request, { toPageData } from '@/utils/request'

// 村集体固定资产接口：village_asset（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAssetList(params) {
  return request({
    url: '/api/demo/village_asset/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageAsset(params) {
  return request({
    url: '/api/demo/village_asset/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAssetDetail(id) {
  return request({
    url: `/api/demo/village_asset/${id}`,
    method: 'get'
  })
}
export function createVillageAsset(data) {
  return request({
    url: '/api/demo/village_asset',
    method: 'post',
    data
  })
}
export function updateVillageAsset(id, data) {
  return request({
    url: '/api/demo/village_asset',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageAsset(id) {
  return request({
    url: `/api/demo/village_asset/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
