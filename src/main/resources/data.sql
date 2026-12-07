INSERT INTO appointment_slots (id,start_time)
VALUES
(1, '09:00'),
(2, '10:30'),
(3, '14:00')
ON CONFLICT (id) DO NOTHING;