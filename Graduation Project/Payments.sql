SELECT * FROM public.payments
ORDER BY id ASC;

DELETE FROM payments;
ALTER SEQUENCE payments_id_seq RESTART WITH 1;