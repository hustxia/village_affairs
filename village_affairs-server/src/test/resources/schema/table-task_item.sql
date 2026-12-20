-- 任务明细 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS task_item (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  task_id bigint DEFAULT NULL COMMENT '任务ID',
  item_name varchar(64) DEFAULT NULL COMMENT '事项名称',
  content text DEFAULT NULL COMMENT '内容',
  assignee_id bigint DEFAULT NULL COMMENT '处理人ID',
  status tinyint DEFAULT NULL COMMENT '状态',
  due_time datetime DEFAULT NULL COMMENT '时间',
  finish_time datetime DEFAULT NULL COMMENT '时间',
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
