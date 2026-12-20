package com.village_affairs.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * VillageMotion 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（village_affairs_village_motion:*）。
 */
@Component
public class VillageMotionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /village_motion/page", "village_affairs_village_motion:list");
        m.put("GET /village_motion/tree", "village_affairs_village_motion:list");
        m.put("GET /village_motion/options", "village_affairs_village_motion:list");
        m.put("GET /village_motion/bind-values", "village_affairs_village_motion:list");
        m.put("GET /village_motion/{id}", "village_affairs_village_motion:list");
        m.put("GET /village_motion/{id}/with-children", "village_affairs_village_motion:list");
        m.put("POST /village_motion/export", "village_affairs_village_motion:list");
        m.put("GET /village_motion/import-template", "village_affairs_village_motion:list");
        m.put("GET /village_motion/import/failed", "village_affairs_village_motion:list");
        m.put("POST /village_motion", "village_affairs_village_motion:add");
        m.put("PUT /village_motion", "village_affairs_village_motion:edit");
        m.put("POST /village_motion/import", "village_affairs_village_motion:add");
        m.put("POST /village_motion/save-with-children", "village_affairs_village_motion:edit");
        m.put("DELETE /village_motion/{id}", "village_affairs_village_motion:remove");
        return m;
    }
}
