
CREATE DATABASE IF NOT EXISTS mini_ecommerce CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE mini_ecommerce;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS order_details;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS users;
SET FOREIGN_KEY_CHECKS = 1;

-- 3. Tạo bảng Danh mục (Category) - Mục 2 SRS
CREATE TABLE categories (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(255) NOT NULL
);

-- 4. Tạo bảng Sản phẩm (Product) - Mục 2 SRS
CREATE TABLE products (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(255) NOT NULL,
price DOUBLE NOT NULL,
stock_quantity INT NOT NULL,
category_id BIGINT,
CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- 5. Tạo bảng Đơn hàng (Order) - Mục 2 SRS
CREATE TABLE orders (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
customer_name VARCHAR(255) NOT NULL,
address VARCHAR(255),
order_date DATETIME DEFAULT CURRENT_TIMESTAMP,
total_amount DOUBLE
);

-- 6. Tạo bảng Chi tiết đơn hàng (OrderDetail) - Mục 2 SRS
CREATE TABLE order_details (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
order_id BIGINT,
product_id BIGINT,
quantity INT NOT NULL,
price DOUBLE NOT NULL,
CONSTRAINT fk_detail_order FOREIGN KEY (order_id) REFERENCES orders(id),
CONSTRAINT fk_detail_product FOREIGN KEY (product_id) REFERENCES products(id)
);

-- 7. Tạo bảng Người dùng (User) - Mục 2 SRS
CREATE TABLE users (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(255),
email VARCHAR(255) UNIQUE,
password VARCHAR(255)
);


-- Chèn Danh mục
INSERT INTO categories (name) VALUES ('Laptop'), ('Smartphone'), ('Phụ kiện');

-- Chèn Sản phẩm
INSERT INTO products (name, price, stock_quantity, category_id) VALUES
('MacBook Air M1', 18500000, 10, 1),
('iPhone 15 Pro', 28000000, 5, 2),
('Chuột Logitech G502', 1200000, 20, 3),
('Bàn phím AKKO 3068', 1500000, 15, 3),
('Sạc dự phòng Anker', 800000, 50, 3);

-- Chèn Đơn hàng giả lập (Để hiện Dashboard - Mục 3.3 SRS)
INSERT INTO orders (customer_name, address, order_date, total_amount) VALUES
('Nguyễn Văn A', 'Nha Trang', NOW(), 19700000),
('Trần Thị B', 'TP. HCM', NOW(), 31000000);

-- Chèn Chi tiết đơn hàng (Giả lập SP bán chạy)
-- MacBook (ID: 1) bán 1, Chuột (ID: 3) bán 1, Bàn phím (ID: 4) bán 2, Sạc (ID: 5) bán 10
INSERT INTO order_details (order_id, product_id, quantity, price) VALUES
(1, 1, 1, 18500000),
(1, 3, 1, 1200000),
(2, 4, 2, 1500000),
(2, 5, 10, 800000),
(2, 2, 1, 20000000);

-- Chèn User
INSERT INTO users (name, email, password) VALUES ('Admin', 'admin@gmail.com', '123456');

SELECT 'DATABASE SETUP COMPLETED' AS Message;