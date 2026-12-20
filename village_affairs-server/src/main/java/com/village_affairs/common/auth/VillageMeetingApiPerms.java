package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageMeeting 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_meeting:*）。
 */
@Component
public class VillageMeetingApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_meeting/page", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/tree", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/options", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/bind-values", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/{id}", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/{id}/with-children", "village_affairs_village_meeting:list");
        m.put("POST /village_meeting/export", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/import-template", "village_affairs_village_meeting:list");
        m.put("GET /village_meeting/import/failed", "village_affairs_village_meeting:list");
        m.put("POST /village_meeting", "village_affairs_village_meeting:add");
        m.put("PUT /village_meeting", "village_affairs_village_meeting:edit");
        m.put("POST /village_meeting/import", "village_affairs_village_meeting:add");
        m.put("POST /village_meeting/save-with-children", "village_affairs_village_meeting:edit");
        m.put("DELETE /village_meeting/{id}", "village_affairs_village_meeting:remove");
        return m;
    }
}
