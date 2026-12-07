package com.example.booking;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface AppointmentSlotRepository
        extends JpaRepository<AppointmentSlotEntity, Integer> {

    List<AppointmentSlotEntity> findByBookedFalseOrderByStartTimeAsc();
    @Modifying
    @Transactional
    @Query("""
        UPDATE AppointmentSlotEntity slot
        SET slot.booked = true
        WHERE slot.id = :slotId AND slot.booked = false
        """)
    int markBooked(@Param("slotId") int slotId);
    }