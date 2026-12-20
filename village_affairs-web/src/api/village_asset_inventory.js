import request, { toPageData } from '@/utils/request'

// 资产盘点记录接口：village_asset_inventory（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getVillageAssetInventoryList(params) {
  return request({
    url: '/api/demo/village_asset_inventory/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportVillageAssetInventory(params) {
  return request({
    url: '/api/demo/village_asset_inventory/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getVillageAssetInventoryDetail(id) {
  return request({
    url: `/api/demo/village_asset_inventory/${id}`,
    method: 'get'
  })
}
export function createVillageAssetInventory(data) {
  return request({
    url: '/api/demo/village_asset_inventory',
    method: 'post',
    data
  })
}
export function updateVillageAssetInventory(id, data) {
  return request({
    url: '/api/demo/village_asset_inventory',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteVillageAssetInventory(id) {
  return request({
    url: `/api/demo/village_asset_inventory/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
