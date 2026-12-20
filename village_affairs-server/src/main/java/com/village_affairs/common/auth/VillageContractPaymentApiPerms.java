package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageContractPayment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_contract_payment:*）。
 */
@Component
public class VillageContractPaymentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_contract_payment/page", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/tree", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/options", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/bind-values", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/{id}", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/{id}/with-children", "village_affairs_village_contract_payment:list");
        m.put("POST /village_contract_payment/export", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/import-template", "village_affairs_village_contract_payment:list");
        m.put("GET /village_contract_payment/import/failed", "village_affairs_village_contract_payment:list");
        m.put("POST /village_contract_payment", "village_affairs_village_contract_payment:add");
        m.put("PUT /village_contract_payment", "village_affairs_village_contract_payment:edit");
        m.put("POST /village_contract_payment/import", "village_affairs_village_contract_payment:add");
        m.put("POST /village_contract_payment/save-with-children", "village_affairs_village_contract_payment:edit");
        m.put("DELETE /village_contract_payment/{id}", "village_affairs_village_contract_payment:remove");
        return m;
    }
}
