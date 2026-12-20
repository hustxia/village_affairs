package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Notice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_notice:*）。
 */
@Component
public class NoticeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /notice/page", "village_affairs_notice:list");
        m.put("GET /notice/tree", "village_affairs_notice:list");
        m.put("GET /notice/options", "village_affairs_notice:list");
        m.put("GET /notice/bind-values", "village_affairs_notice:list");
        m.put("GET /notice/{id}", "village_affairs_notice:list");
        m.put("GET /notice/{id}/with-children", "village_affairs_notice:list");
        m.put("POST /notice/export", "village_affairs_notice:list");
        m.put("GET /notice/import-template", "village_affairs_notice:list");
        m.put("GET /notice/import/failed", "village_affairs_notice:list");
        m.put("POST /notice", "village_affairs_notice:add");
        m.put("PUT /notice", "village_affairs_notice:edit");
        m.put("POST /notice/import", "village_affairs_notice:add");
        m.put("POST /notice/save-with-children", "village_affairs_notice:edit");
        m.put("DELETE /notice/{id}", "village_affairs_notice:remove");
        return m;
    }
}
