package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDispute 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_dispute:*）。
 */
@Component
public class VillageDisputeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_dispute/page", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/tree", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/options", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/bind-values", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/{id}", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/{id}/with-children", "village_affairs_village_dispute:list");
        m.put("POST /village_dispute/export", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/import-template", "village_affairs_village_dispute:list");
        m.put("GET /village_dispute/import/failed", "village_affairs_village_dispute:list");
        m.put("POST /village_dispute", "village_affairs_village_dispute:add");
        m.put("PUT /village_dispute", "village_affairs_village_dispute:edit");
        m.put("POST /village_dispute/import", "village_affairs_village_dispute:add");
        m.put("POST /village_dispute/save-with-children", "village_affairs_village_dispute:edit");
        m.put("DELETE /village_dispute/{id}", "village_affairs_village_dispute:remove");
        return m;
    }
}
