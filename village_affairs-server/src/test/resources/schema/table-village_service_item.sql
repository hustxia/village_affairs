-- 便民服务事项 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS village_service_item (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  item_code varchar(64) DEFAULT NULL COMMENT '事项编码',
  item_name varchar(64) DEFAULT NULL COMMENT '事项名称',
  category varchar(64) DEFAULT NULL COMMENT '类别',
  type varchar(64) DEFAULT NULL COMMENT '类型',
  department varchar(64) DEFAULT NULL COMMENT '预算部门',
  limit_days int DEFAULT NULL COMMENT '承诺时限',
  fee decimal(12,2) DEFAULT NULL COMMENT '收费标准',
  material varchar(64) DEFAULT NULL COMMENT '申报材料',
  channel varchar(64) DEFAULT NULL COMMENT '办理渠道',
  status tinyint DEFAULT NULL COMMENT '状态',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  owner_id bigint DEFAULT NULL COMMENT '责任人ID',
  version varchar(32) DEFAULT NULL COMMENT '版本',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
