-- 考核打分明细 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS village_assess_score (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  plan_id bigint DEFAULT NULL COMMENT '计划ID',
  target_id bigint DEFAULT NULL COMMENT 'targetID',
  target_name varchar(64) DEFAULT NULL COMMENT '考核对象名称',
  score decimal(5,2) DEFAULT NULL COMMENT '评分',
  level tinyint DEFAULT NULL COMMENT '级别',
  reviewer_id bigint DEFAULT NULL COMMENT '评审人ID',
  assess_date date DEFAULT NULL COMMENT '日期',
  comment varchar(512) DEFAULT NULL COMMENT '意见',
  status tinyint DEFAULT NULL COMMENT '状态',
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
