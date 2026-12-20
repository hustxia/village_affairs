package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageNotice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_notice:*）。
 */
@Component
public class VillageNoticeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_notice/page", "village_affairs_village_notice:list");
        m.put("GET /village_notice/tree", "village_affairs_village_notice:list");
        m.put("GET /village_notice/options", "village_affairs_village_notice:list");
        m.put("GET /village_notice/bind-values", "village_affairs_village_notice:list");
        m.put("GET /village_notice/{id}", "village_affairs_village_notice:list");
        m.put("GET /village_notice/{id}/with-children", "village_affairs_village_notice:list");
        m.put("POST /village_notice/export", "village_affairs_village_notice:list");
        m.put("GET /village_notice/import-template", "village_affairs_village_notice:list");
        m.put("GET /village_notice/import/failed", "village_affairs_village_notice:list");
        m.put("POST /village_notice", "village_affairs_village_notice:add");
        m.put("PUT /village_notice", "village_affairs_village_notice:edit");
        m.put("POST /village_notice/import", "village_affairs_village_notice:add");
        m.put("POST /village_notice/save-with-children", "village_affairs_village_notice:edit");
        m.put("DELETE /village_notice/{id}", "village_affairs_village_notice:remove");
        return m;
    }
}
