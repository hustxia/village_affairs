package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageTaskScore 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_task_score:*）。
 */
@Component
public class VillageTaskScoreApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_task_score/page", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/tree", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/options", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/bind-values", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/{id}", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/{id}/with-children", "village_affairs_village_task_score:list");
        m.put("POST /village_task_score/export", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/import-template", "village_affairs_village_task_score:list");
        m.put("GET /village_task_score/import/failed", "village_affairs_village_task_score:list");
        m.put("POST /village_task_score", "village_affairs_village_task_score:add");
        m.put("PUT /village_task_score", "village_affairs_village_task_score:edit");
        m.put("POST /village_task_score/import", "village_affairs_village_task_score:add");
        m.put("POST /village_task_score/save-with-children", "village_affairs_village_task_score:edit");
        m.put("DELETE /village_task_score/{id}", "village_affairs_village_task_score:remove");
        return m;
    }
}
