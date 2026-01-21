
package com.ps.moviebooking.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ps.moviebooking.dto.ShowResponse;
import com.ps.moviebooking.entity.Booking;
import com.ps.moviebooking.entity.Show;
import com.ps.moviebooking.repository.BookingRepository;
import com.ps.moviebooking.repository.ShowRepository;

@Service
public class BrowseService {

	  private final BookingRepository bookingRepository;
      private final ShowRepository showRepository;

      public BrowseService(BookingRepository bookingRepository,
                            ShowRepository showRepository) {
          this.bookingRepository = bookingRepository;
          this.showRepository = showRepository;
      }

    public List<ShowResponse> browse(Long movieId, String city, LocalDate date) {
        return showRepository.findShows(movieId, city, date)
                .stream()
                .map(s -> new ShowResponse(
                        s.getTheatre().getName(),
                        s.getShowTime(),
                        s.getAvailableSeats()))
                .collect(Collectors.toList());
        
    }

        @Transactional
        public Booking bookTickets(Long showId, int seats, Long customerId) {

            Show show = showRepository.findById(showId)
                    .orElseThrow(() -> new RuntimeException("Show not found"));

            if (show.getAvailableSeats() < seats) {
                throw new RuntimeException("Not enough seats available");
            }

            show.setAvailableSeats(show.getAvailableSeats() - seats);

            Booking booking = new Booking();
            booking.setShow(show);
            booking.setSeatsBooked(seats);
            booking.setCustomerId(customerId);
            booking.setBookingTime(LocalDateTime.now());
            booking.setTotalAmount(seats * 200); // static pricing

            return bookingRepository.save(booking);
        }

        public Booking getBooking(Long id) {
            return bookingRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Booking not found"));
        }
    
}
