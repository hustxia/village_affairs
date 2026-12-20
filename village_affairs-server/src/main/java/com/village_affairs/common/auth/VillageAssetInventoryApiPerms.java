package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageAssetInventory 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_asset_inventory:*）。
 */
@Component
public class VillageAssetInventoryApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_asset_inventory/page", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/tree", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/options", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/bind-values", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/{id}", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/{id}/with-children", "village_affairs_village_asset_inventory:list");
        m.put("POST /village_asset_inventory/export", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/import-template", "village_affairs_village_asset_inventory:list");
        m.put("GET /village_asset_inventory/import/failed", "village_affairs_village_asset_inventory:list");
        m.put("POST /village_asset_inventory", "village_affairs_village_asset_inventory:add");
        m.put("PUT /village_asset_inventory", "village_affairs_village_asset_inventory:edit");
        m.put("POST /village_asset_inventory/import", "village_affairs_village_asset_inventory:add");
        m.put("POST /village_asset_inventory/save-with-children", "village_affairs_village_asset_inventory:edit");
        m.put("DELETE /village_asset_inventory/{id}", "village_affairs_village_asset_inventory:remove");
        return m;
    }
}
