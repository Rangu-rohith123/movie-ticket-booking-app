package movie_ticket_booking_app.dto;

import java.time.LocalDateTime;

public class ShowRequestDto {

    private LocalDateTime showTime;
    private Double ticketPrice;
    private Long movieId;
    private Long theatreId;

    public ShowRequestDto() {
    }

    public ShowRequestDto(LocalDateTime showTime, Double ticketPrice, Long movieId, Long theatreId) {
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;
        this.movieId = movieId;
        this.theatreId = theatreId;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDateTime showTime) {
        this.showTime = showTime;
    }

    public Double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public Long getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(Long theatreId) {
        this.theatreId = theatreId;
    }
}