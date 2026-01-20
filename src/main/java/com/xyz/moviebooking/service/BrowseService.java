
package com.xyz.moviebooking.service;

import com.xyz.moviebooking.dto.ShowResponse;
import com.xyz.moviebooking.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.List;

@Service
public class BrowseService {

    private final ShowRepository showRepository;

    public BrowseService(ShowRepository showRepository) {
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
}
