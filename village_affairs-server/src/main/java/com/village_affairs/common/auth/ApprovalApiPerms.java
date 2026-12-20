package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Approval 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_approval:*）。
 */
@Component
public class ApprovalApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /approval/page", "village_affairs_approval:list");
        m.put("GET /approval/tree", "village_affairs_approval:list");
        m.put("GET /approval/options", "village_affairs_approval:list");
        m.put("GET /approval/bind-values", "village_affairs_approval:list");
        m.put("GET /approval/{id}", "village_affairs_approval:list");
        m.put("GET /approval/{id}/with-children", "village_affairs_approval:list");
        m.put("POST /approval/export", "village_affairs_approval:list");
        m.put("GET /approval/import-template", "village_affairs_approval:list");
        m.put("GET /approval/import/failed", "village_affairs_approval:list");
        m.put("POST /approval", "village_affairs_approval:add");
        m.put("PUT /approval", "village_affairs_approval:edit");
        m.put("POST /approval/import", "village_affairs_approval:add");
        m.put("POST /approval/save-with-children", "village_affairs_approval:edit");
        m.put("DELETE /approval/{id}", "village_affairs_approval:remove");
        return m;
    }
}
