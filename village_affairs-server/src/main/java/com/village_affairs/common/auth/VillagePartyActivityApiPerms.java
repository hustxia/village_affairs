package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillagePartyActivity 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_party_activity:*）。
 */
@Component
public class VillagePartyActivityApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_party_activity/page", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/tree", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/options", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/bind-values", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/{id}", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/{id}/with-children", "village_affairs_village_party_activity:list");
        m.put("POST /village_party_activity/export", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/import-template", "village_affairs_village_party_activity:list");
        m.put("GET /village_party_activity/import/failed", "village_affairs_village_party_activity:list");
        m.put("POST /village_party_activity", "village_affairs_village_party_activity:add");
        m.put("PUT /village_party_activity", "village_affairs_village_party_activity:edit");
        m.put("POST /village_party_activity/import", "village_affairs_village_party_activity:add");
        m.put("POST /village_party_activity/save-with-children", "village_affairs_village_party_activity:edit");
        m.put("DELETE /village_party_activity/{id}", "village_affairs_village_party_activity:remove");
        return m;
    }
}
