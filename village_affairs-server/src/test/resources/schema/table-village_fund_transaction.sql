-- 资金收支流水 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS village_fund_transaction (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  transaction_no varchar(64) DEFAULT NULL COMMENT '单号',
  account_id bigint DEFAULT NULL COMMENT '账户ID',
  type varchar(64) DEFAULT NULL COMMENT '类型',
  direction varchar(64) DEFAULT NULL COMMENT '收支方向',
  amount decimal(12,2) DEFAULT NULL COMMENT '金额',
  before_balance varchar(64) DEFAULT NULL COMMENT '变更前余额',
  after_balance varchar(64) DEFAULT NULL COMMENT '变更后余额',
  summary varchar(64) DEFAULT NULL COMMENT '摘要',
  transaction_date date DEFAULT NULL COMMENT '日期',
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
