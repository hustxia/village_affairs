package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Dict 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_dict:*）。
 */
@Component
public class DictApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /dict/page", "village_affairs_dict:list");
        m.put("GET /dict/tree", "village_affairs_dict:list");
        m.put("GET /dict/options", "village_affairs_dict:list");
        m.put("GET /dict/bind-values", "village_affairs_dict:list");
        m.put("GET /dict/{id}", "village_affairs_dict:list");
        m.put("GET /dict/{id}/with-children", "village_affairs_dict:list");
        m.put("POST /dict/export", "village_affairs_dict:list");
        m.put("GET /dict/import-template", "village_affairs_dict:list");
        m.put("GET /dict/import/failed", "village_affairs_dict:list");
        m.put("POST /dict", "village_affairs_dict:add");
        m.put("PUT /dict", "village_affairs_dict:edit");
        m.put("POST /dict/import", "village_affairs_dict:add");
        m.put("POST /dict/save-with-children", "village_affairs_dict:edit");
        m.put("DELETE /dict/{id}", "village_affairs_dict:remove");
        return m;
    }
}
