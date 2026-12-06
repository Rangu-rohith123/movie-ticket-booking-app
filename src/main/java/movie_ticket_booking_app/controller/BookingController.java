package movie_ticket_booking_app.controller;

import movie_ticket_booking_app.dto.BookingRequestDto;
import movie_ticket_booking_app.model.Booking;
import movie_ticket_booking_app.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;



    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping
    public Booking createBooking(@RequestBody BookingRequestDto request) {
        return bookingService.addbooking(request);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }
}