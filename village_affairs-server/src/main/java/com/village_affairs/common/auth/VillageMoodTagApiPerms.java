package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageMoodTag 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_mood_tag:*）。
 */
@Component
public class VillageMoodTagApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_mood_tag/page", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/tree", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/options", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/bind-values", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/{id}", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/{id}/with-children", "village_affairs_village_mood_tag:list");
        m.put("POST /village_mood_tag/export", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/import-template", "village_affairs_village_mood_tag:list");
        m.put("GET /village_mood_tag/import/failed", "village_affairs_village_mood_tag:list");
        m.put("POST /village_mood_tag", "village_affairs_village_mood_tag:add");
        m.put("PUT /village_mood_tag", "village_affairs_village_mood_tag:edit");
        m.put("POST /village_mood_tag/import", "village_affairs_village_mood_tag:add");
        m.put("POST /village_mood_tag/save-with-children", "village_affairs_village_mood_tag:edit");
        m.put("DELETE /village_mood_tag/{id}", "village_affairs_village_mood_tag:remove");
        return m;
    }
}
