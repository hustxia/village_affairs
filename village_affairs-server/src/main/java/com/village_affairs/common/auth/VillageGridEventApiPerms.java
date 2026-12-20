package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageGridEvent 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_grid_event:*）。
 */
@Component
public class VillageGridEventApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_grid_event/page", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/tree", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/options", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/bind-values", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/{id}", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/{id}/with-children", "village_affairs_village_grid_event:list");
        m.put("POST /village_grid_event/export", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/import-template", "village_affairs_village_grid_event:list");
        m.put("GET /village_grid_event/import/failed", "village_affairs_village_grid_event:list");
        m.put("POST /village_grid_event", "village_affairs_village_grid_event:add");
        m.put("PUT /village_grid_event", "village_affairs_village_grid_event:edit");
        m.put("POST /village_grid_event/import", "village_affairs_village_grid_event:add");
        m.put("POST /village_grid_event/save-with-children", "village_affairs_village_grid_event:edit");
        m.put("DELETE /village_grid_event/{id}", "village_affairs_village_grid_event:remove");
        return m;
    }
}
