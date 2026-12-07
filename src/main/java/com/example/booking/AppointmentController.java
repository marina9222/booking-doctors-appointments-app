package com.example.booking;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AppointmentController {

    private final List<AppointmentSlot> slots = List.of(
        new AppointmentSlot(1, "09:00"),
        new AppointmentSlot(2, "10:30"),
        new AppointmentSlot(3, "14:00")
    );

    private final Set<Integer> bookedSlotIds = ConcurrentHashMap.newKeySet();

    @GetMapping("/api/slots")
    public List<AppointmentSlot> getAvailableSlots() {
        return slots.stream()
            .filter(slot -> !bookedSlotIds.contains(slot.id()))
            .toList();
    }

    @PostMapping("/api/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentSlot bookSlot(@RequestBody BookingRequest request) {
        AppointmentSlot slot = slots.stream()
            .filter(candidate -> candidate.id() == request.slotId())
            .findFirst()
            .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Slot not found"));

        if (!bookedSlotIds.add(slot.id())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Slot is already booked");
        }

        return slot;
    }

    public record AppointmentSlot(int id, String time) {}
    public record BookingRequest(int slotId) {}
}
