package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageServiceItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_service_item:*）。
 */
@Component
public class VillageServiceItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_service_item/page", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/tree", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/options", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/bind-values", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/{id}", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/{id}/with-children", "village_affairs_village_service_item:list");
        m.put("POST /village_service_item/export", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/import-template", "village_affairs_village_service_item:list");
        m.put("GET /village_service_item/import/failed", "village_affairs_village_service_item:list");
        m.put("POST /village_service_item", "village_affairs_village_service_item:add");
        m.put("PUT /village_service_item", "village_affairs_village_service_item:edit");
        m.put("POST /village_service_item/import", "village_affairs_village_service_item:add");
        m.put("POST /village_service_item/save-with-children", "village_affairs_village_service_item:edit");
        m.put("DELETE /village_service_item/{id}", "village_affairs_village_service_item:remove");
        return m;
    }
}
