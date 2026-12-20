package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ApprovalNode 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_approval_node:*）。
 */
@Component
public class ApprovalNodeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /approval_node/page", "village_affairs_approval_node:list");
        m.put("GET /approval_node/tree", "village_affairs_approval_node:list");
        m.put("GET /approval_node/options", "village_affairs_approval_node:list");
        m.put("GET /approval_node/bind-values", "village_affairs_approval_node:list");
        m.put("GET /approval_node/{id}", "village_affairs_approval_node:list");
        m.put("GET /approval_node/{id}/with-children", "village_affairs_approval_node:list");
        m.put("POST /approval_node/export", "village_affairs_approval_node:list");
        m.put("GET /approval_node/import-template", "village_affairs_approval_node:list");
        m.put("GET /approval_node/import/failed", "village_affairs_approval_node:list");
        m.put("POST /approval_node", "village_affairs_approval_node:add");
        m.put("PUT /approval_node", "village_affairs_approval_node:edit");
        m.put("POST /approval_node/import", "village_affairs_approval_node:add");
        m.put("POST /approval_node/save-with-children", "village_affairs_approval_node:edit");
        m.put("DELETE /approval_node/{id}", "village_affairs_approval_node:remove");
        return m;
    }
}
