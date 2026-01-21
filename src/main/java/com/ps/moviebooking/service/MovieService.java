package com.ps.moviebooking.service;

import com.ps.moviebooking.entity.Movie;
import com.ps.moviebooking.repository.MovieRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

	private final MovieRepository movieRepository;

	public MovieService(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	public Movie saveMovie(Movie movie) {
		return movieRepository.save(movie);
	}

	public Movie getMovieById(Long id) {
		return movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Movie not found"));
	}

	public List<Movie> getAllMovies() {
		return movieRepository.findAll();
	}
}