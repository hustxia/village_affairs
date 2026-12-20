package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageMoodVisit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_mood_visit:*）。
 */
@Component
public class VillageMoodVisitApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_mood_visit/page", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/tree", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/options", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/bind-values", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/{id}", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/{id}/with-children", "village_affairs_village_mood_visit:list");
        m.put("POST /village_mood_visit/export", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/import-template", "village_affairs_village_mood_visit:list");
        m.put("GET /village_mood_visit/import/failed", "village_affairs_village_mood_visit:list");
        m.put("POST /village_mood_visit", "village_affairs_village_mood_visit:add");
        m.put("PUT /village_mood_visit", "village_affairs_village_mood_visit:edit");
        m.put("POST /village_mood_visit/import", "village_affairs_village_mood_visit:add");
        m.put("POST /village_mood_visit/save-with-children", "village_affairs_village_mood_visit:edit");
        m.put("DELETE /village_mood_visit/{id}", "village_affairs_village_mood_visit:remove");
        return m;
    }
}
