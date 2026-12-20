package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDisputeVisit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_dispute_visit:*）。
 */
@Component
public class VillageDisputeVisitApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_dispute_visit/page", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/tree", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/options", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/bind-values", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/{id}", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/{id}/with-children", "village_affairs_village_dispute_visit:list");
        m.put("POST /village_dispute_visit/export", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/import-template", "village_affairs_village_dispute_visit:list");
        m.put("GET /village_dispute_visit/import/failed", "village_affairs_village_dispute_visit:list");
        m.put("POST /village_dispute_visit", "village_affairs_village_dispute_visit:add");
        m.put("PUT /village_dispute_visit", "village_affairs_village_dispute_visit:edit");
        m.put("POST /village_dispute_visit/import", "village_affairs_village_dispute_visit:add");
        m.put("POST /village_dispute_visit/save-with-children", "village_affairs_village_dispute_visit:edit");
        m.put("DELETE /village_dispute_visit/{id}", "village_affairs_village_dispute_visit:remove");
        return m;
    }
}
