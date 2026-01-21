package com.ps.moviebooking.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ps.moviebooking.entity.Movie;
import com.ps.moviebooking.entity.Show;
import com.ps.moviebooking.repository.ShowRepository;
import com.ps.moviebooking.service.MovieBrowseService;

@RestController
@RequestMapping("/api/v1/customers/movies")
public class CustomerMovieController {

    private final MovieBrowseService browseService;
    private final ShowRepository showRepository;

    public CustomerMovieController(MovieBrowseService browseService,
                                   ShowRepository showRepository) {
        this.browseService = browseService;
        this.showRepository = showRepository;
    }

    // Browse movies
    @GetMapping
    public List<Movie> browseMovies(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) String genre) {

        return browseService.browseMovies(city, language, genre);
    }

    // Browse shows by date
    @GetMapping("/{movieId}/shows")
    public List<Show> browseShows(
            @PathVariable Long movieId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        return showRepository.findShows(movieId, null, date);
    }
}
