package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillagePartyMember 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_party_member:*）。
 */
@Component
public class VillagePartyMemberApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_party_member/page", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/tree", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/options", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/bind-values", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/{id}", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/{id}/with-children", "village_affairs_village_party_member:list");
        m.put("POST /village_party_member/export", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/import-template", "village_affairs_village_party_member:list");
        m.put("GET /village_party_member/import/failed", "village_affairs_village_party_member:list");
        m.put("POST /village_party_member", "village_affairs_village_party_member:add");
        m.put("PUT /village_party_member", "village_affairs_village_party_member:edit");
        m.put("POST /village_party_member/import", "village_affairs_village_party_member:add");
        m.put("POST /village_party_member/save-with-children", "village_affairs_village_party_member:edit");
        m.put("DELETE /village_party_member/{id}", "village_affairs_village_party_member:remove");
        return m;
    }
}
