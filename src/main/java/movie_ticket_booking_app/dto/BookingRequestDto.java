package movie_ticket_booking_app.dto;

public class BookingRequestDto {

    private Long showId;
    private String customerName;
    private Integer numberOfSeats;

    public BookingRequestDto() {
    }

    public BookingRequestDto(Long showId, String customerName, Integer numberOfSeats) {
        this.showId = showId;
        this.customerName = customerName;
        this.numberOfSeats = numberOfSeats;
    }

    public Long getShowId() {
        return showId;
    }

    public void setShowId(Long showId) {
        this.showId = showId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Integer getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(Integer numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
}