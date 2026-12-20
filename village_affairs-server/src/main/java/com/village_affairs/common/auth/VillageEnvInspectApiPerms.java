package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageEnvInspect 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_env_inspect:*）。
 */
@Component
public class VillageEnvInspectApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_env_inspect/page", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/tree", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/options", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/bind-values", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/{id}", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/{id}/with-children", "village_affairs_village_env_inspect:list");
        m.put("POST /village_env_inspect/export", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/import-template", "village_affairs_village_env_inspect:list");
        m.put("GET /village_env_inspect/import/failed", "village_affairs_village_env_inspect:list");
        m.put("POST /village_env_inspect", "village_affairs_village_env_inspect:add");
        m.put("PUT /village_env_inspect", "village_affairs_village_env_inspect:edit");
        m.put("POST /village_env_inspect/import", "village_affairs_village_env_inspect:add");
        m.put("POST /village_env_inspect/save-with-children", "village_affairs_village_env_inspect:edit");
        m.put("DELETE /village_env_inspect/{id}", "village_affairs_village_env_inspect:remove");
        return m;
    }
}
