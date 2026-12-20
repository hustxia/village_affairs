package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AuditTrail 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_audit_trail:*）。
 */
@Component
public class AuditTrailApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /audit_trail/page", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/tree", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/options", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/bind-values", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/{id}", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/{id}/with-children", "village_affairs_audit_trail:list");
        m.put("POST /audit_trail/export", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/import-template", "village_affairs_audit_trail:list");
        m.put("GET /audit_trail/import/failed", "village_affairs_audit_trail:list");
        m.put("POST /audit_trail", "village_affairs_audit_trail:add");
        m.put("PUT /audit_trail", "village_affairs_audit_trail:edit");
        m.put("POST /audit_trail/import", "village_affairs_audit_trail:add");
        m.put("POST /audit_trail/save-with-children", "village_affairs_audit_trail:edit");
        m.put("DELETE /audit_trail/{id}", "village_affairs_audit_trail:remove");
        return m;
    }
}
