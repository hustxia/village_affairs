package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageVoteRecord 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_vote_record:*）。
 */
@Component
public class VillageVoteRecordApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_vote_record/page", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/tree", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/options", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/bind-values", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/{id}", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/{id}/with-children", "village_affairs_village_vote_record:list");
        m.put("POST /village_vote_record/export", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/import-template", "village_affairs_village_vote_record:list");
        m.put("GET /village_vote_record/import/failed", "village_affairs_village_vote_record:list");
        m.put("POST /village_vote_record", "village_affairs_village_vote_record:add");
        m.put("PUT /village_vote_record", "village_affairs_village_vote_record:edit");
        m.put("POST /village_vote_record/import", "village_affairs_village_vote_record:add");
        m.put("POST /village_vote_record/save-with-children", "village_affairs_village_vote_record:edit");
        m.put("DELETE /village_vote_record/{id}", "village_affairs_village_vote_record:remove");
        return m;
    }
}
