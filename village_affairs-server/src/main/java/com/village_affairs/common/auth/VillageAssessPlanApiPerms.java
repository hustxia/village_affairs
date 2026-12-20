package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageAssessPlan 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_assess_plan:*）。
 */
@Component
public class VillageAssessPlanApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_assess_plan/page", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/tree", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/options", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/bind-values", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/{id}", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/{id}/with-children", "village_affairs_village_assess_plan:list");
        m.put("POST /village_assess_plan/export", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/import-template", "village_affairs_village_assess_plan:list");
        m.put("GET /village_assess_plan/import/failed", "village_affairs_village_assess_plan:list");
        m.put("POST /village_assess_plan", "village_affairs_village_assess_plan:add");
        m.put("PUT /village_assess_plan", "village_affairs_village_assess_plan:edit");
        m.put("POST /village_assess_plan/import", "village_affairs_village_assess_plan:add");
        m.put("POST /village_assess_plan/save-with-children", "village_affairs_village_assess_plan:edit");
        m.put("DELETE /village_assess_plan/{id}", "village_affairs_village_assess_plan:remove");
        return m;
    }
}
