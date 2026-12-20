package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageDisputeRecord 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_dispute_record:*）。
 */
@Component
public class VillageDisputeRecordApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_dispute_record/page", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/tree", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/options", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/bind-values", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/{id}", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/{id}/with-children", "village_affairs_village_dispute_record:list");
        m.put("POST /village_dispute_record/export", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/import-template", "village_affairs_village_dispute_record:list");
        m.put("GET /village_dispute_record/import/failed", "village_affairs_village_dispute_record:list");
        m.put("POST /village_dispute_record", "village_affairs_village_dispute_record:add");
        m.put("PUT /village_dispute_record", "village_affairs_village_dispute_record:edit");
        m.put("POST /village_dispute_record/import", "village_affairs_village_dispute_record:add");
        m.put("POST /village_dispute_record/save-with-children", "village_affairs_village_dispute_record:edit");
        m.put("DELETE /village_dispute_record/{id}", "village_affairs_village_dispute_record:remove");
        return m;
    }
}
