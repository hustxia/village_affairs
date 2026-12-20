package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillagePartyAssess 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_party_assess:*）。
 */
@Component
public class VillagePartyAssessApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_party_assess/page", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/tree", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/options", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/bind-values", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/{id}", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/{id}/with-children", "village_affairs_village_party_assess:list");
        m.put("POST /village_party_assess/export", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/import-template", "village_affairs_village_party_assess:list");
        m.put("GET /village_party_assess/import/failed", "village_affairs_village_party_assess:list");
        m.put("POST /village_party_assess", "village_affairs_village_party_assess:add");
        m.put("PUT /village_party_assess", "village_affairs_village_party_assess:edit");
        m.put("POST /village_party_assess/import", "village_affairs_village_party_assess:add");
        m.put("POST /village_party_assess/save-with-children", "village_affairs_village_party_assess:edit");
        m.put("DELETE /village_party_assess/{id}", "village_affairs_village_party_assess:remove");
        return m;
    }
}
