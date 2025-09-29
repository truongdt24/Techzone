SELECT * FROM public.order_details
ORDER BY id ASC;

DELETE FROM order_details;
ALTER SEQUENCE order_details_id_seq RESTART WITH 1;