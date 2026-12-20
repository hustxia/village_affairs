package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageServiceEvaluate 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_service_evaluate:*）。
 */
@Component
public class VillageServiceEvaluateApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_service_evaluate/page", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/tree", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/options", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/bind-values", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/{id}", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/{id}/with-children", "village_affairs_village_service_evaluate:list");
        m.put("POST /village_service_evaluate/export", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/import-template", "village_affairs_village_service_evaluate:list");
        m.put("GET /village_service_evaluate/import/failed", "village_affairs_village_service_evaluate:list");
        m.put("POST /village_service_evaluate", "village_affairs_village_service_evaluate:add");
        m.put("PUT /village_service_evaluate", "village_affairs_village_service_evaluate:edit");
        m.put("POST /village_service_evaluate/import", "village_affairs_village_service_evaluate:add");
        m.put("POST /village_service_evaluate/save-with-children", "village_affairs_village_service_evaluate:edit");
        m.put("DELETE /village_service_evaluate/{id}", "village_affairs_village_service_evaluate:remove");
        return m;
    }
}
