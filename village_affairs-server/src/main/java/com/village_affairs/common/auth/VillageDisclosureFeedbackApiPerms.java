package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDisclosureFeedback 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_disclosure_feedback:*）。
 */
@Component
public class VillageDisclosureFeedbackApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_disclosure_feedback/page", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/tree", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/options", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/bind-values", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/{id}", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/{id}/with-children", "village_affairs_village_disclosure_feedback:list");
        m.put("POST /village_disclosure_feedback/export", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/import-template", "village_affairs_village_disclosure_feedback:list");
        m.put("GET /village_disclosure_feedback/import/failed", "village_affairs_village_disclosure_feedback:list");
        m.put("POST /village_disclosure_feedback", "village_affairs_village_disclosure_feedback:add");
        m.put("PUT /village_disclosure_feedback", "village_affairs_village_disclosure_feedback:edit");
        m.put("POST /village_disclosure_feedback/import", "village_affairs_village_disclosure_feedback:add");
        m.put("POST /village_disclosure_feedback/save-with-children", "village_affairs_village_disclosure_feedback:edit");
        m.put("DELETE /village_disclosure_feedback/{id}", "village_affairs_village_disclosure_feedback:remove");
        return m;
    }
}
