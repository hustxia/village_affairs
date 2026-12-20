# 智慧村务管理系统

一套面向乡镇/行政村的**村务数字化管理平台**，覆盖村组区划、房屋土地、网格档案、党建、村务公开、矛盾调解、三资管理、便民服务等 12 大业务域，共 85 张业务表、85 个功能页面。系统由 [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) 根据数据库表结构一键生成前后端代码（DDL → 可运行系统），并保留完整二次开发能力。

## 功能模块

| 业务域 | 页面数 | 主要内容 |
|---|---|---|
| 基础数据 | 7 | 村组区划、村民档案、房屋、户籍等基础台账 |
| 房屋土地 | 4 | 房屋信息、地块、土地承包、土地流转 |
| 网格档案 | 6 | 网格划分、网格员、网格事件、民情日志 |
| 党建管理 | 9 | 党组织、党员、会议、活动、学习记录 |
| 村务公开 | 7 | 村务公示、公开反馈、附件材料 |
| 矛盾调解 | 4 | 纠纷登记、调解记录、调解员、回访跟踪 |
| 三资管理 | 9 | 资金账户、预算、收支流水、资产台账、合同管理 |
| 便民服务 | 6 | 服务事项、办理记录、企业信息 |
| 人居环境 | 4 | 清洁任务、环境设施、巡查、问题整改 |
| 任务督办 | 4 | 任务下发、督办跟踪、办理反馈 |
| 决策分析 | 10 | 看板指标、数据快照、考核评估、统计报表 |
| 系统管理 | 15 | 用户、角色、菜单、审批流、附件、日志、字典等 |

## 技术栈

**后端** `village_affairs-server`

- Java 21 + Spring Boot 3.2.5
- MyBatis-Plus（分页、CRUD、审计字段自动填充）
- MySQL 8.0 + 雪花 ID（Long 转字符串防前端精度丢失）
- Springdoc OpenAPI（Swagger）、Apache POI（Excel 导出）
- 统一返回体、全局异常处理、AOP 审计、登录上下文

**前端** `village_affairs-web`

- Vue 3.4 + Vite 5.2 + Element Plus 2.7
- Vue Router 4 + Vuex 4 + Axios
- 侧边栏菜单由后端权威菜单树（`sys_menu`）重建的路由表驱动

## 目录结构

```
.
├── village_affairs-server/   # 后端：Spring Boot 工程
│   ├── db/                   # 建表、菜单、字典、种子数据 SQL
│   └── src/main/java/com/village_affairs/
│       ├── common/           # 统一返回、异常、鉴权、会话、配置
│       └── <业务模块>/        # entity / mapper / service / controller / dto / vo
└── village_affairs-web/      # 前端：Vue 3 + Vite 工程
    └── src/
        ├── api/              # 各业务表接口
        ├── router/           # gen-routes.js 业务路由（按数据库菜单树生成）
        └── views/            # 85 个业务页面
```

## 快速开始

**环境要求**：JDK 21、Node.js 18+、MySQL 8.0、Maven 3.6+

1. 初始化数据库

   ```bash
   mysql -uroot -p < village_affairs-server/db/init_tables.sql
   # 依次导入 init_menu.sql、init_sys_user.sql、dict.sql、init_seed.sql
   ```

2. 启动后端（默认 8140）

   ```bash
   cd village_affairs-server
   mvn -DskipTests package
   java -jar target/village_affairs-server.jar
   # 接口文档：http://127.0.0.1:8140/swagger-ui.html
   ```

3. 启动前端（默认 9040）

   ```bash
   cd village_affairs-web
   npm install
   npm run dev
   # 访问：http://127.0.0.1:9040
   ```

数据库连接可用环境变量覆盖：`DB_URL`、`DB_USERNAME`、`DB_PASSWORD`。

## 登录说明

- 正式登录：算术验证码 + 账号密码；
- 演示模式：前端启动自动调用 `/auth/demo-login` 签发管理员会话，打开即用；
- 会话持久化于 `sys_session`，支持滑动续期与过期清理；单用户互踢已关闭，多标签页不互相挤下线。

## 数据来源

本系统代码由数据库表结构自动生成，业务菜单与页面归属以 MySQL `village_affairs.sys_menu` 为准；前端路由按该菜单树重建，页面中文标题取自 `gen_table.table_comment`。

---

> 本工程由 [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) 一键生成（DDL → 可运行系统）· [在线演示](https://hustxia.github.io/majiang-codegen/)
