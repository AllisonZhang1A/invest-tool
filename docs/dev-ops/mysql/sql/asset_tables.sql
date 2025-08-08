-- 资产管理系统数据库表结构

-- 资产表
CREATE TABLE IF NOT EXISTS `asset` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '资产名称',
    `amount` DECIMAL(15,2) NOT NULL DEFAULT 0.00 COMMENT '资产金额',
    `type` VARCHAR(20) NOT NULL COMMENT '资产类型：CASH/INVESTMENTS/CRYPTO/PROPERTIES/VEHICLES/OTHER_ASSETS',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `weight` DECIMAL(5,2) DEFAULT NULL COMMENT '权重',
    `change_percentage` DECIMAL(8,4) DEFAULT NULL COMMENT '变化百分比',
    `create_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `user_id` BIGINT NOT NULL DEFAULT 1 COMMENT '用户ID',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name_user` (`name`, `user_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_type` (`type`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资产表';

-- 资产历史记录表
CREATE TABLE IF NOT EXISTS `asset_history` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `asset_id` BIGINT NOT NULL COMMENT '资产ID',
    `amount` DECIMAL(15,2) NOT NULL COMMENT '资产金额',
    `record_time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录时间',
    PRIMARY KEY (`id`),
    KEY `idx_asset_id` (`asset_id`),
    KEY `idx_record_time` (`record_time`),
    CONSTRAINT `fk_asset_history_asset` FOREIGN KEY (`asset_id`) REFERENCES `asset` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资产历史记录表';

-- 插入示例数据
INSERT INTO `asset` (`name`, `amount`, `type`, `remark`, `user_id`) VALUES
('现金存款', 50000.00, 'CASH', '银行活期存款', 1),
('股票投资', 100000.00, 'INVESTMENTS', 'A股投资组合', 1),
('比特币', 20000.00, 'CRYPTO', '数字货币投资', 1),
('房产', 500000.00, 'PROPERTIES', '自住房产', 1),
('汽车', 150000.00, 'VEHICLES', '家用轿车', 1),
('黄金', 30000.00, 'OTHER_ASSETS', '黄金投资', 1);

-- 插入历史记录示例数据
INSERT INTO `asset_history` (`asset_id`, `amount`, `record_time`) VALUES
(1, 50000.00, NOW()),
(2, 100000.00, NOW()),
(3, 20000.00, NOW()),
(4, 500000.00, NOW()),
(5, 150000.00, NOW()),
(6, 30000.00, NOW());
