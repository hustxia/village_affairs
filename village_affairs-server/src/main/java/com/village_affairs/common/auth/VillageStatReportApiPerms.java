package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageStatReport 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_stat_report:*）。
 */
@Component
public class VillageStatReportApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_stat_report/page", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/tree", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/options", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/bind-values", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/{id}", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/{id}/with-children", "village_affairs_village_stat_report:list");
        m.put("POST /village_stat_report/export", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/import-template", "village_affairs_village_stat_report:list");
        m.put("GET /village_stat_report/import/failed", "village_affairs_village_stat_report:list");
        m.put("POST /village_stat_report", "village_affairs_village_stat_report:add");
        m.put("PUT /village_stat_report", "village_affairs_village_stat_report:edit");
        m.put("POST /village_stat_report/import", "village_affairs_village_stat_report:add");
        m.put("POST /village_stat_report/save-with-children", "village_affairs_village_stat_report:edit");
        m.put("DELETE /village_stat_report/{id}", "village_affairs_village_stat_report:remove");
        return m;
    }
}
