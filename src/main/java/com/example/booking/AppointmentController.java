package com.example.booking;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppointmentController {
    @GetMapping("/api/slots")
    public List<AppointmentSlot> getAvailableSlots() {
        return List.of(
            new AppointmentSlot(1, "09:00"),
            new AppointmentSlot(2, "10:30"),
            new AppointmentSlot(3, "14:00")
        );
    }

    public record AppointmentSlot(int id, String time) {}
}

