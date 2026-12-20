package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageSpecialGroup 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_special_group:*）。
 */
@Component
public class VillageSpecialGroupApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_special_group/page", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/tree", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/options", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/bind-values", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/{id}", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/{id}/with-children", "village_affairs_village_special_group:list");
        m.put("POST /village_special_group/export", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/import-template", "village_affairs_village_special_group:list");
        m.put("GET /village_special_group/import/failed", "village_affairs_village_special_group:list");
        m.put("POST /village_special_group", "village_affairs_village_special_group:add");
        m.put("PUT /village_special_group", "village_affairs_village_special_group:edit");
        m.put("POST /village_special_group/import", "village_affairs_village_special_group:add");
        m.put("POST /village_special_group/save-with-children", "village_affairs_village_special_group:edit");
        m.put("DELETE /village_special_group/{id}", "village_affairs_village_special_group:remove");
        return m;
    }
}
