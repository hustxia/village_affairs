package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillagePartyMemberChange 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_party_member_change:*）。
 */
@Component
public class VillagePartyMemberChangeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_party_member_change/page", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/tree", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/options", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/bind-values", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/{id}", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/{id}/with-children", "village_affairs_village_party_member_change:list");
        m.put("POST /village_party_member_change/export", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/import-template", "village_affairs_village_party_member_change:list");
        m.put("GET /village_party_member_change/import/failed", "village_affairs_village_party_member_change:list");
        m.put("POST /village_party_member_change", "village_affairs_village_party_member_change:add");
        m.put("PUT /village_party_member_change", "village_affairs_village_party_member_change:edit");
        m.put("POST /village_party_member_change/import", "village_affairs_village_party_member_change:add");
        m.put("POST /village_party_member_change/save-with-children", "village_affairs_village_party_member_change:edit");
        m.put("DELETE /village_party_member_change/{id}", "village_affairs_village_party_member_change:remove");
        return m;
    }
}
