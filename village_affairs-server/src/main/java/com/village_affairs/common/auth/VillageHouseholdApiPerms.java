package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageHousehold 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_household:*）。
 */
@Component
public class VillageHouseholdApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_household/page", "village_affairs_village_household:list");
        m.put("GET /village_household/tree", "village_affairs_village_household:list");
        m.put("GET /village_household/options", "village_affairs_village_household:list");
        m.put("GET /village_household/bind-values", "village_affairs_village_household:list");
        m.put("GET /village_household/{id}", "village_affairs_village_household:list");
        m.put("GET /village_household/{id}/with-children", "village_affairs_village_household:list");
        m.put("POST /village_household/export", "village_affairs_village_household:list");
        m.put("GET /village_household/import-template", "village_affairs_village_household:list");
        m.put("GET /village_household/import/failed", "village_affairs_village_household:list");
        m.put("POST /village_household", "village_affairs_village_household:add");
        m.put("PUT /village_household", "village_affairs_village_household:edit");
        m.put("POST /village_household/import", "village_affairs_village_household:add");
        m.put("POST /village_household/save-with-children", "village_affairs_village_household:edit");
        m.put("DELETE /village_household/{id}", "village_affairs_village_household:remove");
        return m;
    }
}
