INSERT INTO appointment_slots (id,start_time)
VALUES
(1, '09:00'),
(2, '10:30'),
(3, '14:00')
ON CONFLICT (id) DO NOTHING;

INSERT INTO patients (full_name, email)
VALUES
('John Doe', 'john.doe@example.com'),
('Jane Smith', 'jane.smith@example.com'),
('Alice Johnson', 'alice.johnson@example.com')
ON CONFLICT (email) DO NOTHING;