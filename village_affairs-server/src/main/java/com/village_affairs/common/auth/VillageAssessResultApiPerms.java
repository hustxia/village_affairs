package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageAssessResult 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_assess_result:*）。
 */
@Component
public class VillageAssessResultApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_assess_result/page", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/tree", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/options", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/bind-values", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/{id}", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/{id}/with-children", "village_affairs_village_assess_result:list");
        m.put("POST /village_assess_result/export", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/import-template", "village_affairs_village_assess_result:list");
        m.put("GET /village_assess_result/import/failed", "village_affairs_village_assess_result:list");
        m.put("POST /village_assess_result", "village_affairs_village_assess_result:add");
        m.put("PUT /village_assess_result", "village_affairs_village_assess_result:edit");
        m.put("POST /village_assess_result/import", "village_affairs_village_assess_result:add");
        m.put("POST /village_assess_result/save-with-children", "village_affairs_village_assess_result:edit");
        m.put("DELETE /village_assess_result/{id}", "village_affairs_village_assess_result:remove");
        return m;
    }
}
