package com.example.booking;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentSlotRepository
        extends JpaRepository<AppointmentSlotEntity, Integer> {

    List<AppointmentSlotEntity> findByBookedFalseOrderByStartTimeAsc();
}