package com.example.booking;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppointmentController {
    @GetMapping("/api/slots")
    public List<String> getAvailableSlots() {
        return List.of("09:00" ,"10:30" ,"14:00" );
    }
    
}
