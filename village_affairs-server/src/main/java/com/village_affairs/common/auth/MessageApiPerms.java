package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Message 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_message:*）。
 */
@Component
public class MessageApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /message/page", "village_affairs_message:list");
        m.put("GET /message/tree", "village_affairs_message:list");
        m.put("GET /message/options", "village_affairs_message:list");
        m.put("GET /message/bind-values", "village_affairs_message:list");
        m.put("GET /message/{id}", "village_affairs_message:list");
        m.put("GET /message/{id}/with-children", "village_affairs_message:list");
        m.put("POST /message/export", "village_affairs_message:list");
        m.put("GET /message/import-template", "village_affairs_message:list");
        m.put("GET /message/import/failed", "village_affairs_message:list");
        m.put("POST /message", "village_affairs_message:add");
        m.put("PUT /message", "village_affairs_message:edit");
        m.put("POST /message/import", "village_affairs_message:add");
        m.put("POST /message/save-with-children", "village_affairs_message:edit");
        m.put("DELETE /message/{id}", "village_affairs_message:remove");
        return m;
    }
}
