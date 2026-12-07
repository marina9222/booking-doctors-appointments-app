package com.example.booking;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookingService {

    private final AppointmentSlotRepository repository;
    private final JdbcClient jdbc;

    public BookingService(AppointmentSlotRepository repository, JdbcClient jdbc) {
        this.repository = repository;
        this.jdbc = jdbc;
    }

    @Transactional
    public AppointmentSlotEntity bookSlot(int slotId) {
        AppointmentSlotEntity slot = repository.findById(slotId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Slot not found"
            ));

        if (repository.markBooked(slotId) == 0) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Slot is already booked"
            );
        }

        int insertedRows = jdbc.sql("""
            INSERT INTO bookings (slot_id, patient_id)
            SELECT :slotId, id
            FROM patients
            WHERE email = :email
            """)
            .param("slotId", slotId)
            .param("email", "john.doe@example.com")
            .update();

        if (insertedRows == 0) {
            throw new IllegalStateException("Demo patient John Doe is missing");
        }

        return slot;
    }
}