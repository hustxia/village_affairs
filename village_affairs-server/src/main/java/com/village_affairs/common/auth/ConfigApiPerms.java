package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Config 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_config:*）。
 */
@Component
public class ConfigApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /config/page", "village_affairs_config:list");
        m.put("GET /config/tree", "village_affairs_config:list");
        m.put("GET /config/options", "village_affairs_config:list");
        m.put("GET /config/bind-values", "village_affairs_config:list");
        m.put("GET /config/{id}", "village_affairs_config:list");
        m.put("GET /config/{id}/with-children", "village_affairs_config:list");
        m.put("POST /config/export", "village_affairs_config:list");
        m.put("GET /config/import-template", "village_affairs_config:list");
        m.put("GET /config/import/failed", "village_affairs_config:list");
        m.put("POST /config", "village_affairs_config:add");
        m.put("PUT /config", "village_affairs_config:edit");
        m.put("POST /config/import", "village_affairs_config:add");
        m.put("POST /config/save-with-children", "village_affairs_config:edit");
        m.put("DELETE /config/{id}", "village_affairs_config:remove");
        return m;
    }
}
