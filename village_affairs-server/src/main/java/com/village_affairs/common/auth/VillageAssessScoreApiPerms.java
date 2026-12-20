package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageAssessScore 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_assess_score:*）。
 */
@Component
public class VillageAssessScoreApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_assess_score/page", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/tree", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/options", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/bind-values", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/{id}", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/{id}/with-children", "village_affairs_village_assess_score:list");
        m.put("POST /village_assess_score/export", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/import-template", "village_affairs_village_assess_score:list");
        m.put("GET /village_assess_score/import/failed", "village_affairs_village_assess_score:list");
        m.put("POST /village_assess_score", "village_affairs_village_assess_score:add");
        m.put("PUT /village_assess_score", "village_affairs_village_assess_score:edit");
        m.put("POST /village_assess_score/import", "village_affairs_village_assess_score:add");
        m.put("POST /village_assess_score/save-with-children", "village_affairs_village_assess_score:edit");
        m.put("DELETE /village_assess_score/{id}", "village_affairs_village_assess_score:remove");
        return m;
    }
}
