package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Document 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_document:*）。
 */
@Component
public class DocumentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /document/page", "village_affairs_document:list");
        m.put("GET /document/tree", "village_affairs_document:list");
        m.put("GET /document/options", "village_affairs_document:list");
        m.put("GET /document/bind-values", "village_affairs_document:list");
        m.put("GET /document/{id}", "village_affairs_document:list");
        m.put("GET /document/{id}/with-children", "village_affairs_document:list");
        m.put("POST /document/export", "village_affairs_document:list");
        m.put("GET /document/import-template", "village_affairs_document:list");
        m.put("GET /document/import/failed", "village_affairs_document:list");
        m.put("POST /document", "village_affairs_document:add");
        m.put("PUT /document", "village_affairs_document:edit");
        m.put("POST /document/import", "village_affairs_document:add");
        m.put("POST /document/save-with-children", "village_affairs_document:edit");
        m.put("DELETE /document/{id}", "village_affairs_document:remove");
        return m;
    }
}
