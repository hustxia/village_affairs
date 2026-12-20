package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * TaskItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_task_item:*）。
 */
@Component
public class TaskItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /task_item/page", "village_affairs_task_item:list");
        m.put("GET /task_item/tree", "village_affairs_task_item:list");
        m.put("GET /task_item/options", "village_affairs_task_item:list");
        m.put("GET /task_item/bind-values", "village_affairs_task_item:list");
        m.put("GET /task_item/{id}", "village_affairs_task_item:list");
        m.put("GET /task_item/{id}/with-children", "village_affairs_task_item:list");
        m.put("POST /task_item/export", "village_affairs_task_item:list");
        m.put("GET /task_item/import-template", "village_affairs_task_item:list");
        m.put("GET /task_item/import/failed", "village_affairs_task_item:list");
        m.put("POST /task_item", "village_affairs_task_item:add");
        m.put("PUT /task_item", "village_affairs_task_item:edit");
        m.put("POST /task_item/import", "village_affairs_task_item:add");
        m.put("POST /task_item/save-with-children", "village_affairs_task_item:edit");
        m.put("DELETE /task_item/{id}", "village_affairs_task_item:remove");
        return m;
    }
}
