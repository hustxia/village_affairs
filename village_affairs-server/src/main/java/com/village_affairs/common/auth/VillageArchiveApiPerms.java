package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageArchive 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_archive:*）。
 */
@Component
public class VillageArchiveApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_archive/page", "village_affairs_village_archive:list");
        m.put("GET /village_archive/tree", "village_affairs_village_archive:list");
        m.put("GET /village_archive/options", "village_affairs_village_archive:list");
        m.put("GET /village_archive/bind-values", "village_affairs_village_archive:list");
        m.put("GET /village_archive/{id}", "village_affairs_village_archive:list");
        m.put("GET /village_archive/{id}/with-children", "village_affairs_village_archive:list");
        m.put("POST /village_archive/export", "village_affairs_village_archive:list");
        m.put("GET /village_archive/import-template", "village_affairs_village_archive:list");
        m.put("GET /village_archive/import/failed", "village_affairs_village_archive:list");
        m.put("POST /village_archive", "village_affairs_village_archive:add");
        m.put("PUT /village_archive", "village_affairs_village_archive:edit");
        m.put("POST /village_archive/import", "village_affairs_village_archive:add");
        m.put("POST /village_archive/save-with-children", "village_affairs_village_archive:edit");
        m.put("DELETE /village_archive/{id}", "village_affairs_village_archive:remove");
        return m;
    }
}
