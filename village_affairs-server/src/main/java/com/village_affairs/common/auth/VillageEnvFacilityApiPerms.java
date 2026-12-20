package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageEnvFacility 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_env_facility:*）。
 */
@Component
public class VillageEnvFacilityApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_env_facility/page", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/tree", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/options", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/bind-values", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/{id}", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/{id}/with-children", "village_affairs_village_env_facility:list");
        m.put("POST /village_env_facility/export", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/import-template", "village_affairs_village_env_facility:list");
        m.put("GET /village_env_facility/import/failed", "village_affairs_village_env_facility:list");
        m.put("POST /village_env_facility", "village_affairs_village_env_facility:add");
        m.put("PUT /village_env_facility", "village_affairs_village_env_facility:edit");
        m.put("POST /village_env_facility/import", "village_affairs_village_env_facility:add");
        m.put("POST /village_env_facility/save-with-children", "village_affairs_village_env_facility:edit");
        m.put("DELETE /village_env_facility/{id}", "village_affairs_village_env_facility:remove");
        return m;
    }
}
