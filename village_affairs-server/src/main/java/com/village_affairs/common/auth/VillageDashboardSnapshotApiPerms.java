package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDashboardSnapshot 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_dashboard_snapshot:*）。
 */
@Component
public class VillageDashboardSnapshotApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_dashboard_snapshot/page", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/tree", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/options", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/bind-values", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/{id}", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/{id}/with-children", "village_affairs_village_dashboard_snapshot:list");
        m.put("POST /village_dashboard_snapshot/export", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/import-template", "village_affairs_village_dashboard_snapshot:list");
        m.put("GET /village_dashboard_snapshot/import/failed", "village_affairs_village_dashboard_snapshot:list");
        m.put("POST /village_dashboard_snapshot", "village_affairs_village_dashboard_snapshot:add");
        m.put("PUT /village_dashboard_snapshot", "village_affairs_village_dashboard_snapshot:edit");
        m.put("POST /village_dashboard_snapshot/import", "village_affairs_village_dashboard_snapshot:add");
        m.put("POST /village_dashboard_snapshot/save-with-children", "village_affairs_village_dashboard_snapshot:edit");
        m.put("DELETE /village_dashboard_snapshot/{id}", "village_affairs_village_dashboard_snapshot:remove");
        return m;
    }
}
