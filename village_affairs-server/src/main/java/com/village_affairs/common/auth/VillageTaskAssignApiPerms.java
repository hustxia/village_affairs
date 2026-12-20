package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageTaskAssign 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_task_assign:*）。
 */
@Component
public class VillageTaskAssignApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_task_assign/page", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/tree", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/options", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/bind-values", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/{id}", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/{id}/with-children", "village_affairs_village_task_assign:list");
        m.put("POST /village_task_assign/export", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/import-template", "village_affairs_village_task_assign:list");
        m.put("GET /village_task_assign/import/failed", "village_affairs_village_task_assign:list");
        m.put("POST /village_task_assign", "village_affairs_village_task_assign:add");
        m.put("PUT /village_task_assign", "village_affairs_village_task_assign:edit");
        m.put("POST /village_task_assign/import", "village_affairs_village_task_assign:add");
        m.put("POST /village_task_assign/save-with-children", "village_affairs_village_task_assign:edit");
        m.put("DELETE /village_task_assign/{id}", "village_affairs_village_task_assign:remove");
        return m;
    }
}
