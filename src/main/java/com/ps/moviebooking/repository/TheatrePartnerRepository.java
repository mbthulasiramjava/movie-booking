package com.ps.moviebooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ps.moviebooking.entity.TheatrePartner;

public interface TheatrePartnerRepository extends JpaRepository<TheatrePartner, Long> {
}