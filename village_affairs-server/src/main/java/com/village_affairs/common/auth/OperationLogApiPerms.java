package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * OperationLog 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_operation_log:*）。
 */
@Component
public class OperationLogApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /operation_log/page", "village_affairs_operation_log:list");
        m.put("GET /operation_log/tree", "village_affairs_operation_log:list");
        m.put("GET /operation_log/options", "village_affairs_operation_log:list");
        m.put("GET /operation_log/bind-values", "village_affairs_operation_log:list");
        m.put("GET /operation_log/{id}", "village_affairs_operation_log:list");
        m.put("GET /operation_log/{id}/with-children", "village_affairs_operation_log:list");
        m.put("POST /operation_log/export", "village_affairs_operation_log:list");
        m.put("GET /operation_log/import-template", "village_affairs_operation_log:list");
        m.put("GET /operation_log/import/failed", "village_affairs_operation_log:list");
        m.put("POST /operation_log", "village_affairs_operation_log:add");
        m.put("PUT /operation_log", "village_affairs_operation_log:edit");
        m.put("POST /operation_log/import", "village_affairs_operation_log:add");
        m.put("POST /operation_log/save-with-children", "village_affairs_operation_log:edit");
        m.put("DELETE /operation_log/{id}", "village_affairs_operation_log:remove");
        return m;
    }
}
