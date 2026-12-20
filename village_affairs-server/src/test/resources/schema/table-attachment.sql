-- 附件管理 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS attachment (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  biz_type varchar(64) DEFAULT NULL COMMENT '业务类型',
  biz_id bigint DEFAULT NULL COMMENT '业务ID',
  file_name varchar(64) DEFAULT NULL COMMENT '文件名称',
  file_path varchar(512) DEFAULT NULL COMMENT '文件路径',
  file_size bigint DEFAULT NULL COMMENT '文件大小',
  file_type varchar(64) DEFAULT NULL COMMENT '文件类型',
  upload_by varchar(64) DEFAULT NULL COMMENT '上传人',
  upload_time datetime DEFAULT NULL COMMENT '时间',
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
