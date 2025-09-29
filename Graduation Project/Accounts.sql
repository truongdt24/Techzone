SELECT * FROM public.accounts
ORDER BY username ASC 

INSERT INTO accounts(username,password,fullname,email,phone,address,avatar,roles)
VALUES
('admin','123','John Doe','john@gmail.com','0123456789','221D New York','admin.png','ADMIN'),
('customer1', '123', 'Jane Smith', 'jane.smith@gmail.com', '0987654321', '123A London', 'customer1.png', 'CUSTOMER'),
('customer2', '123', 'Alice Brown', 'alice.brown@gmail.com', '0912345678', '456B Paris', 'customer2.png', 'CUSTOMER'),
('customer3', '123', 'Bob Johnson', 'bob.johnson@gmail.com', '0934567890', '789C Tokyo', 'customer3.png', 'CUSTOMER');