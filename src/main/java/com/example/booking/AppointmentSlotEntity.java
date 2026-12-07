package com.example.booking;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "appointment_slots")
public class AppointmentSlotEntity {

    @Id
    private Integer id;

    @Column(name = "start_time")
    private LocalTime startTime;

    private boolean booked;

    protected AppointmentSlotEntity() {
    }

    public Integer getId() {
        return id;
    }

    public LocalTime getStartTime() {
        return startTime;
    }
}