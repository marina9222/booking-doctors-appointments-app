package com.example.booking;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AppointmentController {

    private final AppointmentSlotRepository repository;

    public AppointmentController(AppointmentSlotRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/slots")
    public List<AppointmentSlot> getAvailableSlots() {
        return repository.findByBookedFalseOrderByStartTimeAsc()
            .stream()
            .map(slot -> toResponse(slot))
            .toList();
    }

    @PostMapping("/api/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentSlot bookSlot(@RequestBody BookingRequest request) {
        AppointmentSlotEntity slot = repository.findById(request.slotId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Slot not found"
            ));

        int updatedRows = repository.markBooked(request.slotId());

        if (updatedRows == 0) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Slot is already booked"
            );
        }

        return toResponse(slot);
    }

    private AppointmentSlot toResponse(AppointmentSlotEntity slot) {
        return new AppointmentSlot(slot.getId(), slot.getStartTime().toString());
    }

    public record AppointmentSlot(int id, String time) {}
    public record BookingRequest(int slotId) {}
}