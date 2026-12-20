package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageServiceApply 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_service_apply:*）。
 */
@Component
public class VillageServiceApplyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_service_apply/page", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/tree", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/options", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/bind-values", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/{id}", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/{id}/with-children", "village_affairs_village_service_apply:list");
        m.put("POST /village_service_apply/export", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/import-template", "village_affairs_village_service_apply:list");
        m.put("GET /village_service_apply/import/failed", "village_affairs_village_service_apply:list");
        m.put("POST /village_service_apply", "village_affairs_village_service_apply:add");
        m.put("PUT /village_service_apply", "village_affairs_village_service_apply:edit");
        m.put("POST /village_service_apply/import", "village_affairs_village_service_apply:add");
        m.put("POST /village_service_apply/save-with-children", "village_affairs_village_service_apply:edit");
        m.put("DELETE /village_service_apply/{id}", "village_affairs_village_service_apply:remove");
        return m;
    }
}
