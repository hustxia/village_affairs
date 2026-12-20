package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageGrid 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_grid:*）。
 */
@Component
public class VillageGridApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_grid/page", "village_affairs_village_grid:list");
        m.put("GET /village_grid/tree", "village_affairs_village_grid:list");
        m.put("GET /village_grid/options", "village_affairs_village_grid:list");
        m.put("GET /village_grid/bind-values", "village_affairs_village_grid:list");
        m.put("GET /village_grid/{id}", "village_affairs_village_grid:list");
        m.put("GET /village_grid/{id}/with-children", "village_affairs_village_grid:list");
        m.put("POST /village_grid/export", "village_affairs_village_grid:list");
        m.put("GET /village_grid/import-template", "village_affairs_village_grid:list");
        m.put("GET /village_grid/import/failed", "village_affairs_village_grid:list");
        m.put("POST /village_grid", "village_affairs_village_grid:add");
        m.put("PUT /village_grid", "village_affairs_village_grid:edit");
        m.put("POST /village_grid/import", "village_affairs_village_grid:add");
        m.put("POST /village_grid/save-with-children", "village_affairs_village_grid:edit");
        m.put("DELETE /village_grid/{id}", "village_affairs_village_grid:remove");
        return m;
    }
}
