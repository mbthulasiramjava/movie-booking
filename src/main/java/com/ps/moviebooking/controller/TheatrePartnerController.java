package com.ps.moviebooking.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ps.moviebooking.entity.TheatrePartner;
import com.ps.moviebooking.service.TheatrePartnerService;

@RestController
@RequestMapping("/api/v1/partners")
public class TheatrePartnerController {

    private final TheatrePartnerService partnerService;

    public TheatrePartnerController(TheatrePartnerService partnerService) {
        this.partnerService = partnerService;
    }

    // Register partner
    @PostMapping
    public TheatrePartner register(@RequestBody TheatrePartner partner) {
        return partnerService.registerPartner(partner);
    }
}
