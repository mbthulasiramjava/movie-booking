
package com.xyz.moviebooking.dto;

import java.time.LocalTime;

public class ShowResponse {
    private String theatreName;
    private LocalTime showTime;
    private int availableSeats;

    public ShowResponse(String theatreName, LocalTime showTime, int availableSeats) {
        this.theatreName = theatreName;
        this.showTime = showTime;
        this.availableSeats = availableSeats;
    }

    public String getTheatreName() { return theatreName; }
    public LocalTime getShowTime() { return showTime; }
    public int getAvailableSeats() { return availableSeats; }
}
