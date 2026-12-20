package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageServiceFlow 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_service_flow:*）。
 */
@Component
public class VillageServiceFlowApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_service_flow/page", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/tree", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/options", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/bind-values", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/{id}", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/{id}/with-children", "village_affairs_village_service_flow:list");
        m.put("POST /village_service_flow/export", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/import-template", "village_affairs_village_service_flow:list");
        m.put("GET /village_service_flow/import/failed", "village_affairs_village_service_flow:list");
        m.put("POST /village_service_flow", "village_affairs_village_service_flow:add");
        m.put("PUT /village_service_flow", "village_affairs_village_service_flow:edit");
        m.put("POST /village_service_flow/import", "village_affairs_village_service_flow:add");
        m.put("POST /village_service_flow/save-with-children", "village_affairs_village_service_flow:edit");
        m.put("DELETE /village_service_flow/{id}", "village_affairs_village_service_flow:remove");
        return m;
    }
}
