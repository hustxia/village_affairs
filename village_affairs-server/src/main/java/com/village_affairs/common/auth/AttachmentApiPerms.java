package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Attachment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_attachment:*）。
 */
@Component
public class AttachmentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /attachment/page", "village_affairs_attachment:list");
        m.put("GET /attachment/tree", "village_affairs_attachment:list");
        m.put("GET /attachment/options", "village_affairs_attachment:list");
        m.put("GET /attachment/bind-values", "village_affairs_attachment:list");
        m.put("GET /attachment/{id}", "village_affairs_attachment:list");
        m.put("GET /attachment/{id}/with-children", "village_affairs_attachment:list");
        m.put("POST /attachment/export", "village_affairs_attachment:list");
        m.put("GET /attachment/import-template", "village_affairs_attachment:list");
        m.put("GET /attachment/import/failed", "village_affairs_attachment:list");
        m.put("POST /attachment", "village_affairs_attachment:add");
        m.put("PUT /attachment", "village_affairs_attachment:edit");
        m.put("POST /attachment/import", "village_affairs_attachment:add");
        m.put("POST /attachment/save-with-children", "village_affairs_attachment:edit");
        m.put("DELETE /attachment/{id}", "village_affairs_attachment:remove");
        return m;
    }
}
