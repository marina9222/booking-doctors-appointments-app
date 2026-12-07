CREATE TABLE IF NOT EXISTS appointment_slots (
    id INT PRIMARY KEY,
    start_time TIME NOT NULL,
    booked BOOLEAN NOT NULL DEFAULT FALSE

);