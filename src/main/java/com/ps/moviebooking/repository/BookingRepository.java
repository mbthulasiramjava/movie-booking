package com.ps.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ps.moviebooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
