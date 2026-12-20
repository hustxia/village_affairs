-- 人居环境检查 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS village_env_inspect (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  inspect_no varchar(64) DEFAULT NULL COMMENT '单号',
  type varchar(64) DEFAULT NULL COMMENT '类型',
  location varchar(255) DEFAULT NULL COMMENT '位置',
  checker_id bigint DEFAULT NULL COMMENT '检查人ID',
  inspect_date date DEFAULT NULL COMMENT '日期',
  result varchar(512) DEFAULT NULL COMMENT '处理结果',
  level tinyint DEFAULT NULL COMMENT '级别',
  problem varchar(64) DEFAULT NULL COMMENT '反映问题',
  status tinyint DEFAULT NULL COMMENT '状态',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  priority tinyint DEFAULT NULL COMMENT '优先级',
  source varchar(64) DEFAULT NULL COMMENT '来源',
  version varchar(32) DEFAULT NULL COMMENT '版本',
  effective_date date DEFAULT NULL COMMENT '生效日期',
  expire_date date DEFAULT NULL COMMENT '失效日期',
  attachment_count int DEFAULT NULL COMMENT '附件数',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
