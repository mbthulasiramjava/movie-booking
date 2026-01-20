
package com.xyz.moviebooking.controller;

import com.xyz.moviebooking.dto.ShowResponse;
import com.xyz.moviebooking.service.BrowseService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/browse")
public class BrowseController {

    private final BrowseService browseService;

    public BrowseController(BrowseService browseService) {
        this.browseService = browseService;
    }

    @GetMapping("/movies/{movieId}/theatres")
    public List<ShowResponse> browse(
            @PathVariable Long movieId,
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return browseService.browse(movieId, city, date);
    }
}
