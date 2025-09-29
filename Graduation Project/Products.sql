SELECT * FROM public.products
ORDER BY id ASC 

INSERT INTO products (name, quantity, price, photo, description, category)
VALUES
('Laptop ASUS TUF Gaming', 10, 1000, 'Laptop ASUS TUF Gaming.jpg', 'A powerful laptop for work and gaming', 1),
('Laptop Dell Inspiron 15', 15, 800, 'Laptop Dell Inspiron 15.jpg', 'A reliable laptop for everyday use', 1),
('Laptop Gaming Acer Nitro V', 12, 1200, 'Laptop Gaming Acer Nitro V.jpg', 'High performance gaming laptop', 1),
('Laptop MSI Gaming Bravo 15', 8, 1100, 'Laptop MSI Gaming Bravo 15.jpg', 'Gaming laptop with impressive graphics', 1),
('LED Light Gaming Headphone', 20, 50, 'LED Light Gaming Headphone.jpg', 'Comfortable gaming headphone with LED lights', 4),
('Logitech G PRO Keyboard', 30, 120, 'Logitech G PRO Keyboard.png', 'A professional mechanical gaming keyboard', 3),
('Redragon M612 Predator Mouse', 25, 40, 'Redragon M612 Predator.jpg', 'Gaming mouse with 6 programmable buttons', 2),
('Redragon M908 Impact Mouse', 18, 50, 'Redragon M908 Impact.jpg', 'Precision gaming mouse with 12 programmable buttons', 2),
('Wireless Headphone BO12', 10, 80, 'Wireless Headphone BO12.jpg', 'Wireless headphones with noise cancelling feature', 4);


DELETE FROM products;
ALTER SEQUENCE products_id_seq RESTART WITH 1;