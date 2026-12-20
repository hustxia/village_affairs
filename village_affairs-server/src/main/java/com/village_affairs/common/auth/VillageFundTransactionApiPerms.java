package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageFundTransaction 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_fund_transaction:*）。
 */
@Component
public class VillageFundTransactionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_fund_transaction/page", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/tree", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/options", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/bind-values", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/{id}", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/{id}/with-children", "village_affairs_village_fund_transaction:list");
        m.put("POST /village_fund_transaction/export", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/import-template", "village_affairs_village_fund_transaction:list");
        m.put("GET /village_fund_transaction/import/failed", "village_affairs_village_fund_transaction:list");
        m.put("POST /village_fund_transaction", "village_affairs_village_fund_transaction:add");
        m.put("PUT /village_fund_transaction", "village_affairs_village_fund_transaction:edit");
        m.put("POST /village_fund_transaction/import", "village_affairs_village_fund_transaction:add");
        m.put("POST /village_fund_transaction/save-with-children", "village_affairs_village_fund_transaction:edit");
        m.put("DELETE /village_fund_transaction/{id}", "village_affairs_village_fund_transaction:remove");
        return m;
    }
}
