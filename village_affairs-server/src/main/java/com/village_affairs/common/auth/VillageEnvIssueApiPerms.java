package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageEnvIssue 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_env_issue:*）。
 */
@Component
public class VillageEnvIssueApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_env_issue/page", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/tree", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/options", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/bind-values", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/{id}", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/{id}/with-children", "village_affairs_village_env_issue:list");
        m.put("POST /village_env_issue/export", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/import-template", "village_affairs_village_env_issue:list");
        m.put("GET /village_env_issue/import/failed", "village_affairs_village_env_issue:list");
        m.put("POST /village_env_issue", "village_affairs_village_env_issue:add");
        m.put("PUT /village_env_issue", "village_affairs_village_env_issue:edit");
        m.put("POST /village_env_issue/import", "village_affairs_village_env_issue:add");
        m.put("POST /village_env_issue/save-with-children", "village_affairs_village_env_issue:edit");
        m.put("DELETE /village_env_issue/{id}", "village_affairs_village_env_issue:remove");
        return m;
    }
}
