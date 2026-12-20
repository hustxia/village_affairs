package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageResource 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_resource:*）。
 */
@Component
public class VillageResourceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_resource/page", "village_affairs_village_resource:list");
        m.put("GET /village_resource/tree", "village_affairs_village_resource:list");
        m.put("GET /village_resource/options", "village_affairs_village_resource:list");
        m.put("GET /village_resource/bind-values", "village_affairs_village_resource:list");
        m.put("GET /village_resource/{id}", "village_affairs_village_resource:list");
        m.put("GET /village_resource/{id}/with-children", "village_affairs_village_resource:list");
        m.put("POST /village_resource/export", "village_affairs_village_resource:list");
        m.put("GET /village_resource/import-template", "village_affairs_village_resource:list");
        m.put("GET /village_resource/import/failed", "village_affairs_village_resource:list");
        m.put("POST /village_resource", "village_affairs_village_resource:add");
        m.put("PUT /village_resource", "village_affairs_village_resource:edit");
        m.put("POST /village_resource/import", "village_affairs_village_resource:add");
        m.put("POST /village_resource/save-with-children", "village_affairs_village_resource:edit");
        m.put("DELETE /village_resource/{id}", "village_affairs_village_resource:remove");
        return m;
    }
}
