package com.example.booking;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppointmentController {

    private final AppointmentSlotRepository repository;
    private final BookingService bookingService;

    public AppointmentController(
            AppointmentSlotRepository repository,
            BookingService bookingService) {
        this.repository = repository;
        this.bookingService = bookingService;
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
        return toResponse(bookingService.bookSlot(request.slotId()));
    }

    private AppointmentSlot toResponse(AppointmentSlotEntity slot) {
        return new AppointmentSlot(slot.getId(), slot.getStartTime().toString());
    }

    public record AppointmentSlot(int id, String time) {}
    public record BookingRequest(int slotId) {}
}