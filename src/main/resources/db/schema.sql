-- 用户表
CREATE TABLE IF NOT EXISTS `t_user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_name` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `deleted` INT DEFAULT 0,
    `create_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `update_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 账单类型表
CREATE TABLE IF NOT EXISTS `t_bill_type` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `parent_id` BIGINT,
    `user_id` BIGINT NOT NULL,
    `name` VARCHAR(50) NOT NULL,
    `type` VARCHAR(10) CHECK(type IN ('INCOME', 'EXPENSE')),
    `icon` VARCHAR(50),
    `color` VARCHAR(20),
    `create_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES t_user(id),
    FOREIGN KEY (parent_id) REFERENCES t_bill_type(id)
);

-- 交易记录表
CREATE TABLE IF NOT EXISTS `t_trade` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `amount` DECIMAL(15,2) NOT NULL,
    `type` VARCHAR(10) CHECK(type IN ('INCOME', 'EXPENSE')),
    `bill_type_id` BIGINT NOT NULL,
    `description` VARCHAR(500),
    `trade_date` DATE NOT NULL,
    `create_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES t_user(id),
    FOREIGN KEY (bill_type_id) REFERENCES t_bill_type(id)
);

-- 预算表
CREATE TABLE IF NOT EXISTS `t_budgets` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `bill_type_id` BIGINT,
    `amount` DECIMAL(15,2) NOT NULL,
    `month_year` VARCHAR(7) NOT NULL, -- 格式: YYYY-MM
    `create_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES t_user(id),
    FOREIGN KEY (bill_type_id) REFERENCES t_bill_type(id)
);
