package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDashboardMetric 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_dashboard_metric:*）。
 */
@Component
public class VillageDashboardMetricApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_dashboard_metric/page", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/tree", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/options", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/bind-values", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/{id}", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/{id}/with-children", "village_affairs_village_dashboard_metric:list");
        m.put("POST /village_dashboard_metric/export", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/import-template", "village_affairs_village_dashboard_metric:list");
        m.put("GET /village_dashboard_metric/import/failed", "village_affairs_village_dashboard_metric:list");
        m.put("POST /village_dashboard_metric", "village_affairs_village_dashboard_metric:add");
        m.put("PUT /village_dashboard_metric", "village_affairs_village_dashboard_metric:edit");
        m.put("POST /village_dashboard_metric/import", "village_affairs_village_dashboard_metric:add");
        m.put("POST /village_dashboard_metric/save-with-children", "village_affairs_village_dashboard_metric:edit");
        m.put("DELETE /village_dashboard_metric/{id}", "village_affairs_village_dashboard_metric:remove");
        return m;
    }
}
