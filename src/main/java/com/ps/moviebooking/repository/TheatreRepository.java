package com.ps.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ps.moviebooking.entity.Theatre;

import java.util.List;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {
    List<Theatre> findByPartnerId(Long partnerId);
}