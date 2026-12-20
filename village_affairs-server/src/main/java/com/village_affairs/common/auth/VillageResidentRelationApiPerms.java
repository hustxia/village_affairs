package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageResidentRelation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_resident_relation:*）。
 */
@Component
public class VillageResidentRelationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_resident_relation/page", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/tree", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/options", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/bind-values", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/{id}", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/{id}/with-children", "village_affairs_village_resident_relation:list");
        m.put("POST /village_resident_relation/export", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/import-template", "village_affairs_village_resident_relation:list");
        m.put("GET /village_resident_relation/import/failed", "village_affairs_village_resident_relation:list");
        m.put("POST /village_resident_relation", "village_affairs_village_resident_relation:add");
        m.put("PUT /village_resident_relation", "village_affairs_village_resident_relation:edit");
        m.put("POST /village_resident_relation/import", "village_affairs_village_resident_relation:add");
        m.put("POST /village_resident_relation/save-with-children", "village_affairs_village_resident_relation:edit");
        m.put("DELETE /village_resident_relation/{id}", "village_affairs_village_resident_relation:remove");
        return m;
    }
}
