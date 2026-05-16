CREATE DATABASE IF NOT EXISTS longmao_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE longmao_db;

CREATE TABLE IF NOT EXISTS sale_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    category VARCHAR(255) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    sale_date DATE NOT NULL,
    region VARCHAR(255) NOT NULL
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

INSERT INTO sale_data (product_name, category, amount, sale_date, region) VALUES
('产品 A', '电子产品', 1200.00, '2023-01-01', '华北'),
('产品 B', '电子产品', 800.00, '2023-01-02', '华南'),
('产品 C', '家具', 450.00, '2023-01-03', '华东'),
('产品 D', '家具', 300.00, '2023-01-04', '华西'),
('产品 E', '服装', 150.00, '2023-01-05', '华北'),
('产品 F', '服装', 200.00, '2023-01-06', '华南'),
('产品 A', '电子产品', 1300.00, '2023-01-07', '华东'),
('产品 B', '电子产品', 850.00, '2023-01-08', '华西'),
('产品 C', '家具', 480.00, '2023-01-09', '华北'),
('产品 D', '家具', 320.00, '2023-01-10', '华南'),
('产品 G', '配饰', 50.00, '2023-01-11', '华东'),
('产品 H', '配饰', 75.00, '2023-01-12', '华西'),
('产品 A', '电子产品', 1250.00, '2023-02-01', '华北'),
('产品 B', '电子产品', 820.00, '2023-02-02', '华南'),
('产品 C', '家具', 460.00, '2023-02-03', '华东');
