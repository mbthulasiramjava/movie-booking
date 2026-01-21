package com.ps.moviebooking.service;

import org.springframework.stereotype.Service;

import com.ps.moviebooking.entity.TheatrePartner;
import com.ps.moviebooking.repository.TheatrePartnerRepository;

@Service
public class TheatrePartnerService {

    private final TheatrePartnerRepository partnerRepository;

    public TheatrePartnerService(TheatrePartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    public TheatrePartner registerPartner(TheatrePartner partner) {
        return partnerRepository.save(partner);
    }

    public TheatrePartner getPartner(Long id) {
        return partnerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partner not found"));
    }
}
