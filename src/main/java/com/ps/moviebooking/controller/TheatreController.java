package com.ps.moviebooking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ps.moviebooking.entity.Theatre;
import com.ps.moviebooking.service.TheatreService;

@RestController
public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    // Add theatre under partner
    @PostMapping("/api/v1/partners/{partnerId}/theatres")
    public Theatre addTheatre(@PathVariable Long partnerId,
                              @RequestBody Theatre theatre) {
        return theatreService.addTheatre(partnerId, theatre);
    }

    // Get theatres by partner
    @GetMapping("/api/v1/partners/{partnerId}/theatres")
    public List<Theatre> getPartnerTheatres(@PathVariable Long partnerId) {
        return theatreService.getTheatresByPartner(partnerId);
    }

    // Update theatre
    @PutMapping("/api/v1/theatres/{theatreId}")
    public Theatre updateTheatre(@PathVariable Long theatreId,
                                 @RequestBody Theatre theatre) {
        return theatreService.updateTheatre(theatreId, theatre);
    }

    // Delete theatre
    @DeleteMapping("/api/v1/theatres/{theatreId}")
    public void deleteTheatre(@PathVariable Long theatreId) {
        theatreService.deleteTheatre(theatreId);
    }
}
