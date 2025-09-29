SELECT * FROM public.orders
ORDER BY id ASC;

DELETE FROM orders;
ALTER SEQUENCE orders_id_seq RESTART WITH 1;