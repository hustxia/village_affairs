package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Tag 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_tag:*）。
 */
@Component
public class TagApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /tag/page", "village_affairs_tag:list");
        m.put("GET /tag/tree", "village_affairs_tag:list");
        m.put("GET /tag/options", "village_affairs_tag:list");
        m.put("GET /tag/bind-values", "village_affairs_tag:list");
        m.put("GET /tag/{id}", "village_affairs_tag:list");
        m.put("GET /tag/{id}/with-children", "village_affairs_tag:list");
        m.put("POST /tag/export", "village_affairs_tag:list");
        m.put("GET /tag/import-template", "village_affairs_tag:list");
        m.put("GET /tag/import/failed", "village_affairs_tag:list");
        m.put("POST /tag", "village_affairs_tag:add");
        m.put("PUT /tag", "village_affairs_tag:edit");
        m.put("POST /tag/import", "village_affairs_tag:add");
        m.put("POST /tag/save-with-children", "village_affairs_tag:edit");
        m.put("DELETE /tag/{id}", "village_affairs_tag:remove");
        return m;
    }
}
