package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageArchiveBorrow 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_archive_borrow:*）。
 */
@Component
public class VillageArchiveBorrowApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_archive_borrow/page", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/tree", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/options", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/bind-values", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/{id}", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/{id}/with-children", "village_affairs_village_archive_borrow:list");
        m.put("POST /village_archive_borrow/export", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/import-template", "village_affairs_village_archive_borrow:list");
        m.put("GET /village_archive_borrow/import/failed", "village_affairs_village_archive_borrow:list");
        m.put("POST /village_archive_borrow", "village_affairs_village_archive_borrow:add");
        m.put("PUT /village_archive_borrow", "village_affairs_village_archive_borrow:edit");
        m.put("POST /village_archive_borrow/import", "village_affairs_village_archive_borrow:add");
        m.put("POST /village_archive_borrow/save-with-children", "village_affairs_village_archive_borrow:edit");
        m.put("DELETE /village_archive_borrow/{id}", "village_affairs_village_archive_borrow:remove");
        return m;
    }
}
