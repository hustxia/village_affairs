package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillagePartyVolunteer 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_party_volunteer:*）。
 */
@Component
public class VillagePartyVolunteerApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_party_volunteer/page", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/tree", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/options", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/bind-values", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/{id}", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/{id}/with-children", "village_affairs_village_party_volunteer:list");
        m.put("POST /village_party_volunteer/export", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/import-template", "village_affairs_village_party_volunteer:list");
        m.put("GET /village_party_volunteer/import/failed", "village_affairs_village_party_volunteer:list");
        m.put("POST /village_party_volunteer", "village_affairs_village_party_volunteer:add");
        m.put("PUT /village_party_volunteer", "village_affairs_village_party_volunteer:edit");
        m.put("POST /village_party_volunteer/import", "village_affairs_village_party_volunteer:add");
        m.put("POST /village_party_volunteer/save-with-children", "village_affairs_village_party_volunteer:edit");
        m.put("DELETE /village_party_volunteer/{id}", "village_affairs_village_party_volunteer:remove");
        return m;
    }
}
