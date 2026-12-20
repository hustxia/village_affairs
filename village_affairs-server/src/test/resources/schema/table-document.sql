-- 文档管理 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS document (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  no varchar(64) DEFAULT NULL COMMENT '单号',
  title varchar(255) DEFAULT NULL COMMENT '标题',
  type varchar(64) DEFAULT NULL COMMENT '类型',
  version varchar(32) DEFAULT NULL COMMENT '版本',
  file_path varchar(512) DEFAULT NULL COMMENT '文件路径',
  owner_id bigint DEFAULT NULL COMMENT '业主ID',
  dept_id bigint DEFAULT NULL COMMENT '部门ID',
  status tinyint DEFAULT NULL COMMENT '状态',
  effective_date date DEFAULT NULL COMMENT '日期',
  expire_date date DEFAULT NULL COMMENT '日期',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  priority tinyint DEFAULT NULL COMMENT '优先级',
  source varchar(64) DEFAULT NULL COMMENT '来源',
  attachment_count int DEFAULT NULL COMMENT '附件数',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
