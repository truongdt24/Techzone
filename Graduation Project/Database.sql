CREATE DATABASE TechZone;

CREATE TABLE roles (
    name VARCHAR(20) PRIMARY KEY
);

CREATE TABLE accounts (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(150) NOT NULL,
    fullname VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(15) NOT NULL,
    avatar VARCHAR(255)
);

CREATE TABLE authorities (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) REFERENCES accounts(username) ON DELETE CASCADE,
    roles VARCHAR(10) DEFAULT 'USER' REFERENCES roles(name) -- ADMIN, USER
);

--------------------------------------------------------------------------------------------

CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL
);

CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    quantity INT DEFAULT 1 NOT NULL,
    price DECIMAL(10, 0) NOT NULL,
    photo VARCHAR(255) NOT NULL,
    description TEXT,
    date DATE NOT NULL DEFAULT CURRENT_DATE,
    category BIGINT REFERENCES Categories(id) ON DELETE CASCADE
);

--------------------------------------------------------------------------------------------

CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    date DATE NOT NULL DEFAULT CURRENT_DATE,
    total NUMERIC(10, 0) NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING', -- PENDING, COMPLETED, CANCELED
    username VARCHAR(50) REFERENCES Accounts(username) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE order_details (
    id BIGSERIAL PRIMARY KEY,
    quantity INT NOT NULL DEFAULT 1,
    price NUMERIC(10, 0) NOT NULL,
    total NUMERIC(10, 0) NOT NULL, -- quantity * price
    orders BIGINT NOT NULL REFERENCES Orders(id) ON DELETE CASCADE,
    product BIGINT NOT NULL REFERENCES Products(id) ON DELETE CASCADE
);

--------------------------------------------------------------------------------------------

CREATE TABLE cart (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    quantity INT DEFAULT 1 NOT NULL,
    price NUMERIC(10, 0) NOT NULL,
    photo VARCHAR(255) NOT NULL,
    date DATE NOT NULL DEFAULT CURRENT_DATE,
    total NUMERIC(10, 0) NOT NULL,
    username VARCHAR(50) NOT NULL REFERENCES Accounts(username) ON DELETE CASCADE ON UPDATE CASCADE,
    products BIGINT NOT NULL REFERENCES Products(id) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE payments (
    id BIGSERIAL PRIMARY KEY,
    amount NUMERIC(10, 0) NOT NULL,
    method VARCHAR(50) NOT NULL, -- CREDIT CARD, CASH
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    address VARCHAR(255) NOT NULL,
    fullname VARCHAR(255) NOT NULL,
	username VARCHAR(50) NOT NULL REFERENCES accounts(username) ON DELETE CASCADE
);

--------------------------------------------------------------------------------------------

DROP TABLE IF EXISTS order_details CASCADE;
DROP TABLE IF EXISTS cart CASCADE;
DROP TABLE IF EXISTS payments CASCADE;
DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS products CASCADE;
DROP TABLE IF EXISTS categories CASCADE;
DROP TABLE IF EXISTS authorities CASCADE;
DROP TABLE IF EXISTS accounts CASCADE;
DROP TABLE IF EXISTS roles CASCADE;

--------------------------------------------------------------------------------------------

INSERT INTO roles(name)
VALUES
('ROLE_ADMIN'),
('ROLE_USER');

INSERT INTO authorities (username, roles)
VALUES 
('admin', 'ROLE_ADMIN'),
('user1', 'ROLE_USER'),
('user2', 'ROLE_USER');

INSERT INTO categories(name)
VALUES
(N'PC'),
(N'SCREEN'),
(N'MOUSE');

INSERT INTO Products (name, description, price, quantity, photo, category) VALUES 
-- Computers
('Alienware Gaming Computer', 'High-performance Alienware computer specialized for gaming', 1700, 10, 'laptopalien.png', 1),
('Dell Office Computer', 'Mid-range Dell computer suitable for office work', 700, 15, 'laptopdell.png', 1),
('HP Gaming Computer', 'High-performance HP computer designed for gaming', 800, 8, 'laphp.png', 1),
('Lenovo Office Computer', 'Stable Lenovo computer configuration for office work', 595, 20, 'laplenovo.png', 1),
('ASUS Mini Computer', 'Compact ASUS mini computer, ideal for limited spaces', 527, 12, 'lapasus.png', 1),
('MSI Gaming Computer', 'MSI computer specialized for gamers with powerful performance', 7440, 5, 'lapmsi.png', 1),
('Acer All-in-One Computer', 'Acer All-in-One computer saving space and convenient', 455, 10, 'lapacer.png', 1),
('Razer Gaming Computer', 'Razer computer with premium design for gamers', 2890, 7, 'laprazer.png', 1),
('HP Office Computer', 'Simple and easy-to-use HP computer for office work', 700, 18, 'laphp.png', 1),
('Gigabyte Gaming Computer', 'High-performance Gigabyte computer for an exceptional gaming experience', 1170, 6, 'lapgigabyte.png', 1),
-- Mouse
('Logitech Gaming Mouse', 'High-sensitivity Logitech mouse designed for gamers', 59, 50, 'chuotlogitech.png', 3),
('Microsoft Office Mouse', 'Compact Microsoft mouse suitable for office work', 25, 30, 'chuotmicrosoft.png', 3),
('Razer Gaming Mouse', 'Ergonomic Razer mouse with high sensitivity', 101, 40, 'chuotrazer.png', 3),
('SteelSeries Rival Mouse', 'SteelSeries Rival mouse with high precision', 70, 20, 'chuotsteel.png', 3),
('HyperX Gaming Mouse', 'HyperX mouse with accurate sensors and quick response time', 46, 15, 'chuothyperx.png', 3),
('Logitech Office Mouse', 'Simple Logitech mouse designed for office work', 36, 30, 'chuotlogitechvp.png', 3),
('Zowie Gaming Mouse', 'Minimalist Zowie mouse for professional gamers', 144, 10, 'chuotzowie.png', 3),
('Dell Wireless Mouse', 'Wireless Dell mouse, easy to connect and use', 19, 20, 'chuotdell.png', 3),
-- Monitors
('Samsung 4K Monitor', 'Samsung 4K resolution monitor with sharp and vivid display', 323, 20, 'mhsamsung4k.png', 2),
('LG Full HD Monitor', 'LG Full HD resolution monitor for clear visual experience', 1318, 25, 'mhlg.png', 2),
('Dell UltraSharp Monitor', 'Dell UltraSharp monitor with high color accuracy', 229, 15, 'mhdell.png', 2),
('ASUS TUF Gaming Monitor', 'ASUS TUF Gaming monitor with 144Hz refresh rate for gamers', 149, 12, 'mhasus.png', 2),
('BenQ 24-inch Monitor', 'BenQ 24-inch monitor suitable for work and entertainment', 468, 18, 'mhbenq.png', 2),
('AOC 27-inch Monitor', 'AOC 27-inch monitor with modern design and high resolution', 89, 10, 'mhaoc.png', 2),
('ViewSonic Monitor', 'ViewSonic monitor with sharp image quality and vibrant colors', 98, 14, 'mhviewsonic.png', 2),
('Samsung Curved Monitor', 'Samsung curved monitor for an immersive viewing experience', 323, 8, 'mhsamsung4k.png', 2),
('LG Gaming Monitor', 'LG gaming monitor with fast response time, ideal for gamers', 246, 10, 'mhlggaming.png', 2),
('Philips 28-inch Monitor', 'Philips 28-inch monitor with HDR technology', 161, 5, 'mhphilip.png', 2);

INSERT INTO orders(date, total, status, username)
VALUES
(CURRENT_DATE, 64, 'PENDING', 'user1'),
(CURRENT_DATE, 128, 'COMPLETED', 'user2');

INSERT INTO order_details(quantity, price, total, orders, product)
VALUES
(1, 64, 64, 1, 1),
(2, 64, 128, 2, 2);

INSERT INTO cart (name, quantity, price, photo, date, total, username, products)
VALUES
('HP Gaming Computer', 1, 800, 'laphp.png', CURRENT_DATE, 800 * 1, 'user1', 3),
('Logitech Gaming Mouse', 2, 59, 'chuotlogitech.png', CURRENT_DATE, 59 * 2, 'user2', 6),
('Samsung 4K Monitor', 3, 323, 'mhsamsung4k.png', CURRENT_DATE, 323 * 3, 'user1', 10),
('Acer All-in-One Computer', 4, 455, 'lapacer.png', CURRENT_DATE, 455 * 4, 'user2', 7);

INSERT INTO payments(amount, method, status, date, orders)
VALUES
(64, 'CREDIT CARD', 'PENDING', CURRENT_TIMESTAMP, 1),
(128, 'CASH', 'COMPLETED', CURRENT_TIMESTAMP, 2);

