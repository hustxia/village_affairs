package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageLandParcel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_land_parcel:*）。
 */
@Component
public class VillageLandParcelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_land_parcel/page", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/tree", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/options", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/bind-values", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/{id}", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/{id}/with-children", "village_affairs_village_land_parcel:list");
        m.put("POST /village_land_parcel/export", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/import-template", "village_affairs_village_land_parcel:list");
        m.put("GET /village_land_parcel/import/failed", "village_affairs_village_land_parcel:list");
        m.put("POST /village_land_parcel", "village_affairs_village_land_parcel:add");
        m.put("PUT /village_land_parcel", "village_affairs_village_land_parcel:edit");
        m.put("POST /village_land_parcel/import", "village_affairs_village_land_parcel:add");
        m.put("POST /village_land_parcel/save-with-children", "village_affairs_village_land_parcel:edit");
        m.put("DELETE /village_land_parcel/{id}", "village_affairs_village_land_parcel:remove");
        return m;
    }
}
