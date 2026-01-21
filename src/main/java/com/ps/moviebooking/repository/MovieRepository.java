package com.ps.moviebooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ps.moviebooking.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	
	 List<Movie> findByLanguageIgnoreCase(String language);

	    List<Movie> findByGenreIgnoreCase(String genre);

	    @Query("SELECT DISTINCT s.movie FROM Show s WHERE s.theatre.city = :city")
	    List<Movie> findMoviesByCity(String city);
}