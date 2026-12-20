-- 土地流转备案 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS village_land_transfer (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  transfer_no varchar(64) DEFAULT NULL COMMENT '单号',
  parcel_id bigint DEFAULT NULL COMMENT 'parcelID',
  transfer_from varchar(64) DEFAULT NULL COMMENT '转出方',
  transfer_to varchar(64) DEFAULT NULL COMMENT '转入方',
  transfer_type varchar(64) DEFAULT NULL COMMENT '流转方式',
  area decimal(12,2) DEFAULT NULL COMMENT '面积',
  amount decimal(12,2) DEFAULT NULL COMMENT '金额',
  start datetime DEFAULT NULL COMMENT '开始时间',
  end datetime DEFAULT NULL COMMENT '结束时间',
  status tinyint DEFAULT NULL COMMENT '状态',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  owner_id bigint DEFAULT NULL COMMENT '责任人ID',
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
