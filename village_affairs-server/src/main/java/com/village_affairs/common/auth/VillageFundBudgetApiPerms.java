package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageFundBudget 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_fund_budget:*）。
 */
@Component
public class VillageFundBudgetApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_fund_budget/page", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/tree", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/options", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/bind-values", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/{id}", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/{id}/with-children", "village_affairs_village_fund_budget:list");
        m.put("POST /village_fund_budget/export", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/import-template", "village_affairs_village_fund_budget:list");
        m.put("GET /village_fund_budget/import/failed", "village_affairs_village_fund_budget:list");
        m.put("POST /village_fund_budget", "village_affairs_village_fund_budget:add");
        m.put("PUT /village_fund_budget", "village_affairs_village_fund_budget:edit");
        m.put("POST /village_fund_budget/import", "village_affairs_village_fund_budget:add");
        m.put("POST /village_fund_budget/save-with-children", "village_affairs_village_fund_budget:edit");
        m.put("DELETE /village_fund_budget/{id}", "village_affairs_village_fund_budget:remove");
        return m;
    }
}
