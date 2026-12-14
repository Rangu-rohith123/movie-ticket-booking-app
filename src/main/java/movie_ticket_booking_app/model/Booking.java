package movie_ticket_booking_app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private Integer numberOfSeats;

    private Double totalPrice;

    private LocalDateTime bookingTime;

    @ManyToOne
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    public Booking() {
    }

    public Booking(String customerName, Integer numberOfSeats, Double totalPrice, LocalDateTime bookingTime, Show show) {
        this.customerName = customerName;
        this.numberOfSeats = numberOfSeats;
        this.totalPrice = totalPrice;
        this.bookingTime = bookingTime;
        this.show = show;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }
}