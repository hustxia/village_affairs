package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageTask 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_task:*）。
 */
@Component
public class VillageTaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_task/page", "village_affairs_village_task:list");
        m.put("GET /village_task/tree", "village_affairs_village_task:list");
        m.put("GET /village_task/options", "village_affairs_village_task:list");
        m.put("GET /village_task/bind-values", "village_affairs_village_task:list");
        m.put("GET /village_task/{id}", "village_affairs_village_task:list");
        m.put("GET /village_task/{id}/with-children", "village_affairs_village_task:list");
        m.put("POST /village_task/export", "village_affairs_village_task:list");
        m.put("GET /village_task/import-template", "village_affairs_village_task:list");
        m.put("GET /village_task/import/failed", "village_affairs_village_task:list");
        m.put("POST /village_task", "village_affairs_village_task:add");
        m.put("PUT /village_task", "village_affairs_village_task:edit");
        m.put("POST /village_task/import", "village_affairs_village_task:add");
        m.put("POST /village_task/save-with-children", "village_affairs_village_task:edit");
        m.put("DELETE /village_task/{id}", "village_affairs_village_task:remove");
        return m;
    }
}
