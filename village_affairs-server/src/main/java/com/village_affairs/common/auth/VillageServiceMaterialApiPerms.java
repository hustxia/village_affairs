package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageServiceMaterial 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_service_material:*）。
 */
@Component
public class VillageServiceMaterialApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_service_material/page", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/tree", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/options", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/bind-values", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/{id}", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/{id}/with-children", "village_affairs_village_service_material:list");
        m.put("POST /village_service_material/export", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/import-template", "village_affairs_village_service_material:list");
        m.put("GET /village_service_material/import/failed", "village_affairs_village_service_material:list");
        m.put("POST /village_service_material", "village_affairs_village_service_material:add");
        m.put("PUT /village_service_material", "village_affairs_village_service_material:edit");
        m.put("POST /village_service_material/import", "village_affairs_village_service_material:add");
        m.put("POST /village_service_material/save-with-children", "village_affairs_village_service_material:edit");
        m.put("DELETE /village_service_material/{id}", "village_affairs_village_service_material:remove");
        return m;
    }
}
