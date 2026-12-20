package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDisclosureFile 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_disclosure_file:*）。
 */
@Component
public class VillageDisclosureFileApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_disclosure_file/page", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/tree", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/options", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/bind-values", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/{id}", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/{id}/with-children", "village_affairs_village_disclosure_file:list");
        m.put("POST /village_disclosure_file/export", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/import-template", "village_affairs_village_disclosure_file:list");
        m.put("GET /village_disclosure_file/import/failed", "village_affairs_village_disclosure_file:list");
        m.put("POST /village_disclosure_file", "village_affairs_village_disclosure_file:add");
        m.put("PUT /village_disclosure_file", "village_affairs_village_disclosure_file:edit");
        m.put("POST /village_disclosure_file/import", "village_affairs_village_disclosure_file:add");
        m.put("POST /village_disclosure_file/save-with-children", "village_affairs_village_disclosure_file:edit");
        m.put("DELETE /village_disclosure_file/{id}", "village_affairs_village_disclosure_file:remove");
        return m;
    }
}
