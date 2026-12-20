package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Feedback 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_feedback:*）。
 */
@Component
public class FeedbackApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /feedback/page", "village_affairs_feedback:list");
        m.put("GET /feedback/tree", "village_affairs_feedback:list");
        m.put("GET /feedback/options", "village_affairs_feedback:list");
        m.put("GET /feedback/bind-values", "village_affairs_feedback:list");
        m.put("GET /feedback/{id}", "village_affairs_feedback:list");
        m.put("GET /feedback/{id}/with-children", "village_affairs_feedback:list");
        m.put("POST /feedback/export", "village_affairs_feedback:list");
        m.put("GET /feedback/import-template", "village_affairs_feedback:list");
        m.put("GET /feedback/import/failed", "village_affairs_feedback:list");
        m.put("POST /feedback", "village_affairs_feedback:add");
        m.put("PUT /feedback", "village_affairs_feedback:edit");
        m.put("POST /feedback/import", "village_affairs_feedback:add");
        m.put("POST /feedback/save-with-children", "village_affairs_feedback:edit");
        m.put("DELETE /feedback/{id}", "village_affairs_feedback:remove");
        return m;
    }
}
