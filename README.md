<div align="center">

# 智慧村务管理系统

**面向乡镇 / 行政村的村务数字化管理后台 · 12 大业务域 / 85 张业务表 / 85 个功能页面**
前后端分离 · 端点级接口鉴权 · 审批流 · 操作审计 · Excel 导出 · 数据库表结构一键生成

[![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MyBatis-Plus](https://img.shields.io/badge/MyBatis--Plus-3.5.5-2f6f9f?style=flat-square)](https://baomidou.com/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=flat-square&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Vue](https://img.shields.io/badge/Vue-3.4-42b883?style=flat-square&logo=vuedotjs&logoColor=white)](https://vuejs.org/)
[![Element Plus](https://img.shields.io/badge/Element%20Plus-2.7-409EFF?style=flat-square)](https://element-plus.org/)
[![Vite](https://img.shields.io/badge/Vite-5.4-646CFF?style=flat-square&logo=vite&logoColor=white)](https://vitejs.dev/)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen?style=flat-square)](#参与贡献)

<img src="docs/images/resident-list.png" alt="村民人口档案" width="100%" />

<sub>村民人口档案：左侧 12 个业务域菜单，右侧列表支持详情、编辑、删除与 Excel 导出</sub>

[功能模块](#功能模块) · [界面预览](#界面预览) · [架构设计](#架构设计) · [快速开始](#快速开始) · [接口示例](#接口示例) · [平台能力](#平台能力)

</div>

---

> **English**: Smart Village Affairs Management System — a full-stack admin platform for township and village governance in China. 12 business domains, 85 tables, 85 pages, built with Java 21, Spring Boot 3.2.5, MyBatis-Plus, MySQL 8, Vue 3, Vite and Element Plus. Includes endpoint-level authorization, approval workflows, operation audit and Excel export; the codebase was generated end-to-end with Majiang CodeGen.

<!-- 搜索关键词：智慧村务 村务管理系统 乡村数字化 村务公开 网格管理 三资管理 党建 矛盾调解 便民服务 Java 21 Spring Boot 3 Vue 3 MyBatis-Plus MySQL 全栈源码 毕业设计 开源项目 village affairs management system rural governance smart village java spring boot vue3 graduation project -->

## 这个项目解决什么

村务系统的难点不在「做个增删改查」，而在于业务面太散：人口户籍、房屋土地、网格治理、党建、三务公开、矛盾调解、集体三资、便民服务、人居环境、任务督办、决策分析，每个口子都有自己的台账和报表。大多数开源后台只给脚手架，业务全靠自己填。

本项目把一条完整的村务业务链做成了可运行系统：

- **业务够全**：12 个业务域、85 个功能页面共用同一套「分页查询 / 详情 / 主子表 / 导出 / 增删改」接口范式，菜单与页面按数据库菜单树自动装配。
- **权限够细**：每个模块随代码生成 `*ApiPerms` 端点-权限映射（`POST /village_resident/page → village_affairs_village_resident:list`），接口漏登记即被拒；前端按钮用 `v-hasPermi` 同源控制。
- **台账够真**：村民档案、资金收支流水、集体经济合同、三务公开、纠纷调解、网格事件，都是乡镇实际在用的表结构，字段带审计列（`deleted / create_by / create_time / update_by / update_time`）。
- **导出够用**：列表条件即导出条件，Excel 导出走 POI，字典列输出中文标签而不是数字码值。
- **可以直接抄**：统一返回体、全局异常、登录会话、操作审计、审批流、字典与表单元数据，都是能搬进自己项目的实现。

> 适合三类人：想学 **Spring Boot 3 + Vue 3 全栈后台** 的开发者、需要村务 / 政务系统二次开发的团队、找简历项目或毕设题目的同学。

<details>
<summary>English</summary>

A full-stack **village affairs management system** built with **Spring Boot 3.2.5 (Java 21) + MyBatis-Plus + MySQL 8** and **Vue 3 + Element Plus + Vite**. It ships 85 working pages across 12 domains — residents & households, housing & land, grid governance, Party building, village disclosure, dispute mediation, collective assets/funds/contracts, public services, environment inspection, task supervision and analytics — on top of a reusable admin base: token session, endpoint-level API permissions, approval flow, operation audit, data dictionary, Excel export and MyBatis-Plus CRUD conventions. Demo login: `admin / admin123`.

</details>

## 界面预览

| 资金收支流水（三资管理） | 三务公开信息（村务公开） |
| --- | --- |
| <img src="docs/images/fund-transaction.png" alt="资金收支流水" width="100%" /> | <img src="docs/images/disclosure.png" alt="三务公开信息" width="100%" /> |
| 收入/支出方向、金额、变更前后余额一目了然，条件即导出条件 | 类别 / 类型 / 发布人 / 发布时间的公开台账，附件与反馈独立成表 |

## 功能模块

| 业务域 | 页面数 | 主要内容 |
| --- | --- | --- |
| 基础数据 | 7 | 村组区划、户籍户档案、村民人口档案、家庭成员关系、人口变动、特殊群体、村集体经营主体 |
| 房屋土地 | 4 | 农村房屋台账、土地确权地块、土地承包合同、土地流转备案 |
| 网格档案 | 6 | 治理网格、网格员、网格事件上报、村务档案目录、档案附件清单、档案借阅登记 |
| 党建管理 | 9 | 村党组织、党员档案、组织关系变动、三会一课、主题党日、学习记录、党费、民主评议、志愿服务 |
| 村务公开 | 7 | 三务公开信息、公开附件、意见反馈、村民代表会议、议议案、民主表决事项与明细 |
| 矛盾调解 | 4 | 矛盾纠纷案件、人民调解员档案、调解记录、结案回访 |
| 三资管理 | 9 | 固定资产、资产变动、资产盘点、资源性资产、集体经济合同、合同款项收付、资金账户、收支流水、年度预算 |
| 便民服务 | 6 | 服务事项、办事申请、申报材料、办理环节、办件评价、帮办代办员 |
| 人居环境 | 4 | 人居环境检查、环境问题工单、保洁清运任务、环卫设施台账 |
| 任务督办 | 4 | 重点工作督办、任务分派、办理反馈、考核评分 |
| 决策分析 | 10 | 村情大屏指标、大屏数据快照、民情日志/走访/标签、考核方案与打分、通知公告、统计报表 |
| 系统管理 | 15 | 审批单与节点、附件、操作日志、通知公告、文档、任务与明细、意见反馈、标签、字典、配置、审计追踪、站内消息 |

<details>
<summary>展开查看 85 个页面清单</summary>

- **基础数据** 村组区划、户籍户档案、村民人口档案、家庭成员关系、人口变动记录、特殊群体台账、村集体经营主体
- **房屋土地** 农村房屋台账、土地确权地块、土地承包合同、土地流转备案
- **网格档案** 治理网格、网格员管理、网格事件上报、村务档案目录、档案附件清单、档案借阅登记
- **党建管理** 村党组织、党员档案、党员组织关系变动、三会一课记录、主题党日活动、党员学习记录、党费缴纳记录、党员民主评议、党员志愿服务
- **村务公开** 三务公开信息、公开信息附件、公开意见反馈、村民代表会议、村民议议案、民主表决事项、表决明细记录
- **矛盾调解** 矛盾纠纷案件、人民调解员档案、纠纷调解记录、调解结案回访
- **三资管理** 村集体固定资产、资产变动登记、资产盘点记录、村集体资源性资产、集体经济合同、合同款项收付、村集体资金账户、资金收支流水、村级年度财务预算
- **便民服务** 便民服务事项、便民办事申请、办事申报材料、办事办理环节、办件评价反馈、帮办代办员管理
- **人居环境** 人居环境检查、环境问题工单、保洁清运任务、环卫设施台账
- **任务督办** 重点工作督办、督办任务分派、督办办理反馈、督办考核评分
- **决策分析** 村情大屏指标、大屏数据快照、民情日志记录、民情走访记录、民情标签管理、村干考核方案、考核打分明细、考核结果汇总、村务通知公告、村务统计报表
- **系统管理** 审批单、审批节点、附件管理、操作日志、通知公告、文档管理、任务管理、任务明细、意见反馈、标签管理、标签关联、数据字典、系统配置、审计追踪、站内消息

</details>

## 技术栈

| 层次 | 技术选型 |
| --- | --- |
| 后端 | Java 21、Spring Boot 3.2.5、MyBatis-Plus 3.5.5、MySQL 8、Lombok、SpringDoc OpenAPI 2.3、Apache POI 5.2 |
| 安全 | Token 会话（`sys_session` 滑动续期）、算术验证码、RBAC 菜单权限 + 端点级接口权限、`v-hasPermi` 按钮控制 |
| 前端 | Vue 3.4、Vue Router 4、Vuex 4、Element Plus 2.7、Axios、Vite 5.4 |
| 构建 | Maven、npm + Vite（开发端口 9040，代理 `/dev-api` → 8140） |
| 测试 | JUnit 5 + Spring Boot Test + MockMvc + H2（MySQL 兼容模式） |

## 架构设计

```mermaid
flowchart LR
    B[浏览器<br/>Vue 3 + Element Plus] -->|Axios / Token| P[Vite Dev Proxy / Nginx]
    P --> C[Controller 层<br/>分页·详情·主子表·导入导出]
    C --> S[Service 层<br/>MyBatis-Plus CRUD·审批流]
    S --> M[Mapper 层<br/>条件构造 + 逻辑删除]
    M --> D[(MySQL 8<br/>85 张业务表 + 系统表)]
    C --> A[横切能力<br/>端点鉴权·操作审计·异常·字典]
    F[前端路由<br/>gen-routes.js] -.- C
    N[(sys_menu<br/>菜单树)] --> F
```

**数据主线**：`村组区划 → 户籍户 → 村民人口 → 房屋 / 地块 → 承包与流转`，党建、公开、调解、三资、便民、环境、督办全部挂在这条主线上，统计口径天然统一。

**代码生成链路**（本仓库代码的真正来源）：

```mermaid
flowchart LR
    DDL[业务表 DDL] --> G[gen_table 表配置]
    G --> T[模板渲染<br/>entity / mapper / service / controller / vue]
    T --> R[可运行系统<br/>85 页面 + 85 接口]
    R --> H[手写区<br/>// gen:end 之后]
```

**工程约定**：生成代码带 `// <gen:begin key="...">` 标记，标记区内随表结构重新生成，标记之后是「手写区」（Controller 与 Vue 页面都留了手写区），自定义逻辑不会被覆盖。

## 快速开始

### 1. 初始化数据库（MySQL 8）

```sql
CREATE DATABASE village_affairs DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

按顺序执行 `village_affairs-server/db/` 下脚本：

| 顺序 | 脚本 | 作用 |
| --- | --- | --- |
| 1 | `init_tables.sql` | 85 张业务表（含审计列与逻辑删除） |
| 2 | `init_sys_user.sql` | 用户 / 角色 / 菜单 / 会话 / 日志表 + 默认账号 |
| 3 | `init_menu.sql` | 菜单与按钮权限注册（决定侧边栏与路由） |
| 4 | `dict.sql` | 数据字典（性别、状态、公开类别等） |
| 5 | `init_seed.sql` | 演示数据（村民档案、资金流水、公开台账、纠纷案件等） |
| 6 | `init_sys_flow.sql` | 审批流表 |

### 2. 启动后端（端口 8140）

```bash
cd village_affairs-server
mvn -DskipTests package
java -jar target/village_affairs-server.jar
```

- 默认数据源 `localhost:3306/village_affairs`（root/root），可用 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD` 覆盖。
- 接口文档：`http://127.0.0.1:8140/swagger-ui.html`

### 3. 启动前端（端口 9040）

```bash
cd village_affairs-web
npm install
npm run dev
```

访问 `http://127.0.0.1:9040`。侧边栏菜单由后端菜单树（`sys_menu`）驱动，前端路由见 `src/router/gen-routes.js`。

### 4. 默认账号

| 账号 | 密码 | 说明 |
| --- | --- | --- |
| admin | admin123 | 超级管理员，菜单与接口权限点直通（`*:*:*`） |

演示模式：前端启动时自动调用 `POST /auth/demo-login` 签发管理员会话，打开即用，不需要登录页。

## 接口示例

```bash
# 1. 取令牌（演示登录）
curl -s -X POST http://127.0.0.1:8140/auth/demo-login \
  -H 'Content-Type: application/json' -d '{}'

# 2. 分页查询村民档案（列表统一 POST + JSON，pageNum/pageSize 分页）
curl -s -X POST http://127.0.0.1:8140/village_resident/page \
  -H "Authorization: Bearer <token>" -H 'Content-Type: application/json' \
  -d '{"pageNum":1,"pageSize":10}'

# 3. 导出 Excel（与列表同一套筛选条件，导出所见即所得）
curl -s -X POST http://127.0.0.1:8140/village_resident/export \
  -H "Authorization: Bearer <token>" -H 'Content-Type: application/json' \
  -d '{}' -o village_resident.xlsx

# 4. 详情 / 主子表一次取全
curl -s "http://127.0.0.1:8140/village_resident/1" -H "Authorization: Bearer <token>"
curl -s "http://127.0.0.1:8140/village_resident/1/with-children" -H "Authorization: Bearer <token>"
```

每个业务模块的接口集合一致：`POST /page`、`POST /export`、`GET /{id}`、`GET /{id}/with-children`、`POST /save-with-children`、`POST`（新增）、`PUT`（修改）、`DELETE /{id}`。

## 平台能力

| 能力 | 说明 |
| --- | --- |
| 统一协议 | `Result<T>` 统一返回体、全局异常处理、参数校验（`@Valid`）、雪花 ID 转字符串防精度丢失 |
| 端点级鉴权 | 每个模块生成 `*ApiPerms` 端点-权限映射，`PermissionChecker` 拦截未登记接口；前端 `v-hasPermi` 同源控制按钮 |
| 会话与登录 | Token 会话持久化到 `sys_session`、滑动续期与过期清理；算术验证码登录 + 演示免登录 |
| 审计留痕 | `@Log` + AOP 记录操作类型与入参，IP 归属地解析（Ip2Region），登录与操作日志可查 |
| 审批流 | 内置流程服务与审批记录，业务单据可接入提交 / 审批 / 驳回 |
| 主子表 | `with-children` / `save-with-children` 一次读写主表与明细，详情抽屉按明细表分页签 |
| Excel 导出 | 列表条件即导出条件，POI 生成 xlsx，字典列输出中文标签，文件名 UTF-8 编码 |
| 数据权限 | `DataScopeInterceptor.register(表, 列, self/dept)` 按表登记，登记后自动拼条件，不改生成代码即可隔离数据 |
| 列表体验 | 页面页头显示标题 / 描述 / 记录数，分页条数可选，详情抽屉与表格固定操作列 |

## 测试与构建

```bash
cd village_affairs-server && mvn test     # 86 个测试类：H2 内存库（MySQL 兼容模式）+ MockMvc 集成测试，建表脚本见 src/test/resources/schema
cd village_affairs-web && npm run build   # 生产构建
```

## 数据来源与二次开发

本仓库代码由数据库表结构自动生成：业务菜单与页面归属以 `village_affairs.sys_menu` 为准，前端路由按该菜单树重建，页面中文标题取自 `gen_table.table_comment`。要新增一个业务模块，通常是「建表 → 在平台导入表配置 → 生成代码 → 在 `sys_menu` 注册菜单」，而不是手写 8 个文件。

## 更新日志

- **2026-12** 补齐 README 与界面截图；列表页统一页头（标题 / 描述 / 记录数）、详情抽屉与主子表读写；导出条件与列表条件对齐，字典列导出中文。
- **2026-11** 端点级接口权限注册（85 个模块 `*ApiPerms`）、审批流服务、操作审计与 IP 归属地、会话滑动续期。

## 参与贡献

欢迎 Issue 与 PR：补充业务表与页面、完善测试、优化前端交互、修订文档都可以。

如果这个项目帮你省下了搭脚手架的时间，点个 **Star** 是对作者最直接的鼓励。

---

<sub>关键词：智慧村务 / 村务管理系统源码 / 数字乡村 / 乡村振兴信息化 / 三资管理 / 村务公开 / 网格治理 / 党建管理 / Spring Boot 3 项目 / Vue 3 Admin / Element Plus / MyBatis-Plus / RBAC 权限 / 审批流 / Excel 导出 / Java 全栈 / 毕业设计 / 课程设计 / 政务后台</sub>

<br/>

> 本工程由 [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) 一键生成（DDL → 可运行系统）· [在线演示](https://hustxia.github.io/majiang-codegen/)

---

<!-- TRAFFIC-BOOST:START -->

## 相关项目与全仓导航

| 分组 | 仓库 |
|---|---|
| 代码生成器 | [majiang-codegen](https://github.com/hustxia/majiang-codegen) · [majiang-codegen-mcp](https://github.com/hustxia/majiang-codegen-mcp) · [codegen-from-scratch](https://github.com/hustxia/codegen-from-scratch) |
| 行业系统 | [erp_system](https://github.com/hustxia/erp_system) · [supplier_procurement](https://github.com/hustxia/supplier_procurement) · [hotel](https://github.com/hustxia/hotel) · [village_affairs](https://github.com/hustxia/village_affairs) · [property_management](https://github.com/hustxia/property_management) · [wms_warehouse-cloud](https://github.com/hustxia/wms_warehouse-cloud) |
| 开源中文书 | [Anti-fraud-Guide](https://github.com/hustxia/Anti-fraud-Guide) · [love-studies](https://github.com/hustxia/love-studies) · [life-stop-loss-handbook](https://github.com/hustxia/life-stop-loss-handbook) |

> 全部 16 个仓库导航见作者主页：<https://github.com/hustxia> · 参与贡献见 [CONTRIBUTING](.github/CONTRIBUTING.md)
<!-- TRAFFIC-BOOST:END -->
