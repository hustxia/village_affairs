-- 审计追踪 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS audit_trail (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  biz_type varchar(64) DEFAULT NULL COMMENT '业务类型',
  biz_id bigint DEFAULT NULL COMMENT '业务ID',
  action varchar(64) DEFAULT NULL COMMENT '动作',
  actor_id bigint DEFAULT NULL COMMENT '操作人ID',
  actor_name varchar(128) DEFAULT NULL COMMENT '名称',
  detail varchar(512) DEFAULT NULL COMMENT '详情',
  ip varchar(64) DEFAULT NULL COMMENT 'IP地址',
  action_time datetime DEFAULT NULL COMMENT '时间',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  source varchar(64) DEFAULT NULL COMMENT '来源',
  version varchar(32) DEFAULT NULL COMMENT '版本',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
