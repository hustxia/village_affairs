-- 民情日志记录 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS village_mood_log (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  log_no varchar(64) DEFAULT NULL COMMENT '民情编号',
  resident_id bigint DEFAULT NULL COMMENT 'residentID',
  type varchar(64) DEFAULT NULL COMMENT '类型',
  content text DEFAULT NULL COMMENT '内容',
  location varchar(255) DEFAULT NULL COMMENT '位置',
  level tinyint DEFAULT NULL COMMENT '级别',
  reporter_id bigint DEFAULT NULL COMMENT 'reporterID',
  handle_status varchar(64) DEFAULT NULL COMMENT '办理状态',
  result varchar(512) DEFAULT NULL COMMENT '处理结果',
  status tinyint DEFAULT NULL COMMENT '状态',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  owner_id bigint DEFAULT NULL COMMENT '责任人ID',
  source varchar(64) DEFAULT NULL COMMENT '来源',
  version varchar(32) DEFAULT NULL COMMENT '版本',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
