package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageArea 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_area:*）。
 */
@Component
public class VillageAreaApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_area/page", "village_affairs_village_area:list");
        m.put("GET /village_area/tree", "village_affairs_village_area:list");
        m.put("GET /village_area/options", "village_affairs_village_area:list");
        m.put("GET /village_area/bind-values", "village_affairs_village_area:list");
        m.put("GET /village_area/{id}", "village_affairs_village_area:list");
        m.put("GET /village_area/{id}/with-children", "village_affairs_village_area:list");
        m.put("POST /village_area/export", "village_affairs_village_area:list");
        m.put("GET /village_area/import-template", "village_affairs_village_area:list");
        m.put("GET /village_area/import/failed", "village_affairs_village_area:list");
        m.put("POST /village_area", "village_affairs_village_area:add");
        m.put("PUT /village_area", "village_affairs_village_area:edit");
        m.put("POST /village_area/import", "village_affairs_village_area:add");
        m.put("POST /village_area/save-with-children", "village_affairs_village_area:edit");
        m.put("DELETE /village_area/{id}", "village_affairs_village_area:remove");
        return m;
    }
}
