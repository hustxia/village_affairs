package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageFundAccount 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_fund_account:*）。
 */
@Component
public class VillageFundAccountApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_fund_account/page", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/tree", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/options", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/bind-values", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/{id}", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/{id}/with-children", "village_affairs_village_fund_account:list");
        m.put("POST /village_fund_account/export", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/import-template", "village_affairs_village_fund_account:list");
        m.put("GET /village_fund_account/import/failed", "village_affairs_village_fund_account:list");
        m.put("POST /village_fund_account", "village_affairs_village_fund_account:add");
        m.put("PUT /village_fund_account", "village_affairs_village_fund_account:edit");
        m.put("POST /village_fund_account/import", "village_affairs_village_fund_account:add");
        m.put("POST /village_fund_account/save-with-children", "village_affairs_village_fund_account:edit");
        m.put("DELETE /village_fund_account/{id}", "village_affairs_village_fund_account:remove");
        return m;
    }
}
