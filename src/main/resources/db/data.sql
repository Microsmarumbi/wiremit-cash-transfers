
-- ==========================================
-- WIREMIT TRANSFERS SAMPLE DATA
-- ==========================================

-- 1. CUSTOMERS (3)
INSERT INTO customers (full_name, email, phone) VALUES
('John Moyo', 'john.moyo@example.com', '+263771111111'),
('Mary Dube', 'mary.dube@example.com', '+263772222222'),
('Peter Ndlovu', 'peter.ndlovu@example.com', '+263773333333'),
('Sarah Chirwa', 'sarah.chirwa@example.com', '+263778888888');

-- 2. RECIPIENTS (4)
INSERT INTO recipients (customer_id, full_name, phone) VALUES
(1, 'Alice Moyo', '+263774444444'),
(1, 'Brian Moyo', '+263775555555'),
(2, 'Grace Dube', '+263776666666'),
(3, 'David Ndlovu', '+263777777777');

-- 3. TRANSFERS (10)
INSERT INTO transfers
(customer_id, recipient_id, amount, fee, total, status, created_at)
VALUES

-- Customer 1
(1, 1, 50.00, 2.00, 52.00, 'PAID', CURRENT_TIMESTAMP - INTERVAL '5 days'),
(1, 2, 100.00, 3.00, 103.00, 'PENDING', CURRENT_TIMESTAMP - INTERVAL '2 hours'),
(1, 1, 200.00, 6.00, 206.00, 'FAILED', CURRENT_TIMESTAMP - INTERVAL '3 days'),
(1, 2, 10.00, 2.00, 12.00, 'CANCELLED', CURRENT_TIMESTAMP - INTERVAL '1 day'),

-- Customer 2
(2, 3, 75.00, 2.25, 77.25, 'PAID', CURRENT_TIMESTAMP - INTERVAL '4 days'),
(2, 3, 150.00, 4.50, 154.50, 'PENDING', CURRENT_TIMESTAMP - INTERVAL '30 minutes'),
(2, 3, 500.00, 15.00, 515.00, 'PAID', CURRENT_TIMESTAMP - INTERVAL '10 days'),

-- Customer 3
(3, 4, 1000.00, 30.00, 1030.00, 'PAID', CURRENT_TIMESTAMP - INTERVAL '2 days'),
(3, 4, 25.00, 2.00, 27.00, 'FAILED', CURRENT_TIMESTAMP - INTERVAL '6 days'),
(3, 4, 300.00, 9.00, 309.00, 'PENDING', CURRENT_TIMESTAMP - INTERVAL '3 hours');
