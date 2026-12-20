package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDisclosure 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_disclosure:*）。
 */
@Component
public class VillageDisclosureApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_disclosure/page", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/tree", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/options", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/bind-values", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/{id}", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/{id}/with-children", "village_affairs_village_disclosure:list");
        m.put("POST /village_disclosure/export", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/import-template", "village_affairs_village_disclosure:list");
        m.put("GET /village_disclosure/import/failed", "village_affairs_village_disclosure:list");
        m.put("POST /village_disclosure", "village_affairs_village_disclosure:add");
        m.put("PUT /village_disclosure", "village_affairs_village_disclosure:edit");
        m.put("POST /village_disclosure/import", "village_affairs_village_disclosure:add");
        m.put("POST /village_disclosure/save-with-children", "village_affairs_village_disclosure:edit");
        m.put("DELETE /village_disclosure/{id}", "village_affairs_village_disclosure:remove");
        return m;
    }
}
