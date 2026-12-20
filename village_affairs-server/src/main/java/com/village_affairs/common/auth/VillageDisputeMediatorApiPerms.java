package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDisputeMediator 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_dispute_mediator:*）。
 */
@Component
public class VillageDisputeMediatorApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_dispute_mediator/page", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/tree", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/options", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/bind-values", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/{id}", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/{id}/with-children", "village_affairs_village_dispute_mediator:list");
        m.put("POST /village_dispute_mediator/export", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/import-template", "village_affairs_village_dispute_mediator:list");
        m.put("GET /village_dispute_mediator/import/failed", "village_affairs_village_dispute_mediator:list");
        m.put("POST /village_dispute_mediator", "village_affairs_village_dispute_mediator:add");
        m.put("PUT /village_dispute_mediator", "village_affairs_village_dispute_mediator:edit");
        m.put("POST /village_dispute_mediator/import", "village_affairs_village_dispute_mediator:add");
        m.put("POST /village_dispute_mediator/save-with-children", "village_affairs_village_dispute_mediator:edit");
        m.put("DELETE /village_dispute_mediator/{id}", "village_affairs_village_dispute_mediator:remove");
        return m;
    }
}
