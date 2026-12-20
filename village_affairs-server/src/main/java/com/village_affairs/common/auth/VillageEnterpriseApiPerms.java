package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageEnterprise 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_enterprise:*）。
 */
@Component
public class VillageEnterpriseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_enterprise/page", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/tree", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/options", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/bind-values", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/{id}", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/{id}/with-children", "village_affairs_village_enterprise:list");
        m.put("POST /village_enterprise/export", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/import-template", "village_affairs_village_enterprise:list");
        m.put("GET /village_enterprise/import/failed", "village_affairs_village_enterprise:list");
        m.put("POST /village_enterprise", "village_affairs_village_enterprise:add");
        m.put("PUT /village_enterprise", "village_affairs_village_enterprise:edit");
        m.put("POST /village_enterprise/import", "village_affairs_village_enterprise:add");
        m.put("POST /village_enterprise/save-with-children", "village_affairs_village_enterprise:edit");
        m.put("DELETE /village_enterprise/{id}", "village_affairs_village_enterprise:remove");
        return m;
    }
}
