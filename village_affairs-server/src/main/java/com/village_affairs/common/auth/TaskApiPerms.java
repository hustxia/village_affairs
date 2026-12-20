package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Task 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_task:*）。
 */
@Component
public class TaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /task/page", "village_affairs_task:list");
        m.put("GET /task/tree", "village_affairs_task:list");
        m.put("GET /task/options", "village_affairs_task:list");
        m.put("GET /task/bind-values", "village_affairs_task:list");
        m.put("GET /task/{id}", "village_affairs_task:list");
        m.put("GET /task/{id}/with-children", "village_affairs_task:list");
        m.put("POST /task/export", "village_affairs_task:list");
        m.put("GET /task/import-template", "village_affairs_task:list");
        m.put("GET /task/import/failed", "village_affairs_task:list");
        m.put("POST /task", "village_affairs_task:add");
        m.put("PUT /task", "village_affairs_task:edit");
        m.put("POST /task/import", "village_affairs_task:add");
        m.put("POST /task/save-with-children", "village_affairs_task:edit");
        m.put("DELETE /task/{id}", "village_affairs_task:remove");
        return m;
    }
}
