package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TagRef 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_tag_ref:*）。
 */
@Component
public class TagRefApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /tag_ref/page", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/tree", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/options", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/bind-values", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/{id}", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/{id}/with-children", "village_affairs_tag_ref:list");
        m.put("POST /tag_ref/export", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/import-template", "village_affairs_tag_ref:list");
        m.put("GET /tag_ref/import/failed", "village_affairs_tag_ref:list");
        m.put("POST /tag_ref", "village_affairs_tag_ref:add");
        m.put("PUT /tag_ref", "village_affairs_tag_ref:edit");
        m.put("POST /tag_ref/import", "village_affairs_tag_ref:add");
        m.put("POST /tag_ref/save-with-children", "village_affairs_tag_ref:edit");
        m.put("DELETE /tag_ref/{id}", "village_affairs_tag_ref:remove");
        return m;
    }
}
