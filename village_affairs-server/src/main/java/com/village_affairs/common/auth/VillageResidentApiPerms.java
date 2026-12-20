package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageResident 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_resident:*）。
 */
@Component
public class VillageResidentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_resident/page", "village_affairs_village_resident:list");
        m.put("GET /village_resident/tree", "village_affairs_village_resident:list");
        m.put("GET /village_resident/options", "village_affairs_village_resident:list");
        m.put("GET /village_resident/bind-values", "village_affairs_village_resident:list");
        m.put("GET /village_resident/{id}", "village_affairs_village_resident:list");
        m.put("GET /village_resident/{id}/with-children", "village_affairs_village_resident:list");
        m.put("POST /village_resident/export", "village_affairs_village_resident:list");
        m.put("GET /village_resident/import-template", "village_affairs_village_resident:list");
        m.put("GET /village_resident/import/failed", "village_affairs_village_resident:list");
        m.put("POST /village_resident", "village_affairs_village_resident:add");
        m.put("PUT /village_resident", "village_affairs_village_resident:edit");
        m.put("POST /village_resident/import", "village_affairs_village_resident:add");
        m.put("POST /village_resident/save-with-children", "village_affairs_village_resident:edit");
        m.put("DELETE /village_resident/{id}", "village_affairs_village_resident:remove");
        return m;
    }
}
