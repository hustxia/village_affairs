package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageAsset 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_asset:*）。
 */
@Component
public class VillageAssetApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_asset/page", "village_affairs_village_asset:list");
        m.put("GET /village_asset/tree", "village_affairs_village_asset:list");
        m.put("GET /village_asset/options", "village_affairs_village_asset:list");
        m.put("GET /village_asset/bind-values", "village_affairs_village_asset:list");
        m.put("GET /village_asset/{id}", "village_affairs_village_asset:list");
        m.put("GET /village_asset/{id}/with-children", "village_affairs_village_asset:list");
        m.put("POST /village_asset/export", "village_affairs_village_asset:list");
        m.put("GET /village_asset/import-template", "village_affairs_village_asset:list");
        m.put("GET /village_asset/import/failed", "village_affairs_village_asset:list");
        m.put("POST /village_asset", "village_affairs_village_asset:add");
        m.put("PUT /village_asset", "village_affairs_village_asset:edit");
        m.put("POST /village_asset/import", "village_affairs_village_asset:add");
        m.put("POST /village_asset/save-with-children", "village_affairs_village_asset:edit");
        m.put("DELETE /village_asset/{id}", "village_affairs_village_asset:remove");
        return m;
    }
}
