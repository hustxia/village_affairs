package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillagePartyLearning 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_party_learning:*）。
 */
@Component
public class VillagePartyLearningApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_party_learning/page", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/tree", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/options", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/bind-values", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/{id}", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/{id}/with-children", "village_affairs_village_party_learning:list");
        m.put("POST /village_party_learning/export", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/import-template", "village_affairs_village_party_learning:list");
        m.put("GET /village_party_learning/import/failed", "village_affairs_village_party_learning:list");
        m.put("POST /village_party_learning", "village_affairs_village_party_learning:add");
        m.put("PUT /village_party_learning", "village_affairs_village_party_learning:edit");
        m.put("POST /village_party_learning/import", "village_affairs_village_party_learning:add");
        m.put("POST /village_party_learning/save-with-children", "village_affairs_village_party_learning:edit");
        m.put("DELETE /village_party_learning/{id}", "village_affairs_village_party_learning:remove");
        return m;
    }
}
