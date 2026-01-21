package com.ps.moviebooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ps.moviebooking.entity.Movie;
import com.ps.moviebooking.repository.MovieRepository;

@Service
public class MovieBrowseService {

    private final MovieRepository movieRepository;

    public MovieBrowseService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> browseMovies(String city, String language, String genre) {

        if (city != null) return movieRepository.findMoviesByCity(city);
        if (language != null) return movieRepository.findByLanguageIgnoreCase(language);
        if (genre != null) return movieRepository.findByGenreIgnoreCase(genre);

        return movieRepository.findAll();
    }
}

