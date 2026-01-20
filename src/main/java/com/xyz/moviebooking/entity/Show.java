
package com.xyz.moviebooking.entity;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Movie movie;

    @ManyToOne
    private Theatre theatre;

    private LocalDate showDate;
    private LocalTime showTime;
    private int availableSeats;

    public Long getId() { return id; }
    public Movie getMovie() { return movie; }
    public Theatre getTheatre() { return theatre; }
    public LocalDate getShowDate() { return showDate; }
    public LocalTime getShowTime() { return showTime; }
    public int getAvailableSeats() { return availableSeats; }

    public void setId(Long id) { this.id = id; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public void setTheatre(Theatre theatre) { this.theatre = theatre; }
    public void setShowDate(LocalDate showDate) { this.showDate = showDate; }
    public void setShowTime(LocalTime showTime) { this.showTime = showTime; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
}
