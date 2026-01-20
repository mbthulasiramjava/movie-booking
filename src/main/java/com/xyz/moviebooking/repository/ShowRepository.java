
package com.xyz.moviebooking.repository;

import com.xyz.moviebooking.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("SELECT s FROM Show s WHERE s.movie.id = :movieId AND s.theatre.city = :city AND s.showDate = :date")
    List<Show> findShows(Long movieId, String city, LocalDate date);
}
