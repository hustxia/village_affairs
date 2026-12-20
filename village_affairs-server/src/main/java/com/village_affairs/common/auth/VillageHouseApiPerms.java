package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageHouse 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_house:*）。
 */
@Component
public class VillageHouseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_house/page", "village_affairs_village_house:list");
        m.put("GET /village_house/tree", "village_affairs_village_house:list");
        m.put("GET /village_house/options", "village_affairs_village_house:list");
        m.put("GET /village_house/bind-values", "village_affairs_village_house:list");
        m.put("GET /village_house/{id}", "village_affairs_village_house:list");
        m.put("GET /village_house/{id}/with-children", "village_affairs_village_house:list");
        m.put("POST /village_house/export", "village_affairs_village_house:list");
        m.put("GET /village_house/import-template", "village_affairs_village_house:list");
        m.put("GET /village_house/import/failed", "village_affairs_village_house:list");
        m.put("POST /village_house", "village_affairs_village_house:add");
        m.put("PUT /village_house", "village_affairs_village_house:edit");
        m.put("POST /village_house/import", "village_affairs_village_house:add");
        m.put("POST /village_house/save-with-children", "village_affairs_village_house:edit");
        m.put("DELETE /village_house/{id}", "village_affairs_village_house:remove");
        return m;
    }
}
