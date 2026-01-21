package com.ps.moviebooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ps.moviebooking.entity.Theatre;
import com.ps.moviebooking.entity.TheatrePartner;
import com.ps.moviebooking.repository.TheatreRepository;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final TheatrePartnerService partnerService;

    public TheatreService(TheatreRepository theatreRepository,
                          TheatrePartnerService partnerService) {
        this.theatreRepository = theatreRepository;
        this.partnerService = partnerService;
    }

    public Theatre addTheatre(Long partnerId, Theatre theatre) {
        TheatrePartner partner = partnerService.getPartner(partnerId);
        theatre.setPartner(partner);
        return theatreRepository.save(theatre);
    }

    public List<Theatre> getTheatresByPartner(Long partnerId) {
        return theatreRepository.findByPartnerId(partnerId);
    }

    public Theatre updateTheatre(Long id, Theatre updated) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        theatre.setName(updated.getName());
        theatre.setCity(updated.getCity());

        return theatreRepository.save(theatre);
    }

    public void deleteTheatre(Long id) {
        theatreRepository.deleteById(id);
    }
}
