package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageServiceAgent 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_service_agent:*）。
 */
@Component
public class VillageServiceAgentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_service_agent/page", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/tree", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/options", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/bind-values", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/{id}", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/{id}/with-children", "village_affairs_village_service_agent:list");
        m.put("POST /village_service_agent/export", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/import-template", "village_affairs_village_service_agent:list");
        m.put("GET /village_service_agent/import/failed", "village_affairs_village_service_agent:list");
        m.put("POST /village_service_agent", "village_affairs_village_service_agent:add");
        m.put("PUT /village_service_agent", "village_affairs_village_service_agent:edit");
        m.put("POST /village_service_agent/import", "village_affairs_village_service_agent:add");
        m.put("POST /village_service_agent/save-with-children", "village_affairs_village_service_agent:edit");
        m.put("DELETE /village_service_agent/{id}", "village_affairs_village_service_agent:remove");
        return m;
    }
}
