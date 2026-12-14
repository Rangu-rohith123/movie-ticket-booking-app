package movie_ticket_booking_app.service;

import movie_ticket_booking_app.dto.BookingRequestDto;
import movie_ticket_booking_app.model.Booking;
import movie_ticket_booking_app.model.Movie;
import movie_ticket_booking_app.model.Show;
import movie_ticket_booking_app.repository.BookingRepository;
import movie_ticket_booking_app.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {


    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;

    public BookingService(BookingRepository bookingRepository ,ShowRepository showRepository){
this.bookingRepository=bookingRepository;
this.showRepository=showRepository;
    }


    public Booking addbooking(BookingRequestDto request){
        Show show =showRepository.findById(request.getShowId()).orElseThrow(()-> new RuntimeException("Show not found with id: " + request.getShowId()));

        double totalPrice = show.getTicketPrice() * request.getNumberOfSeats();

        Booking booking = new Booking();
        booking.setCustomerName(request.getCustomerName());
        booking.setNumberOfSeats(request.getNumberOfSeats());
        booking.setTotalPrice(totalPrice);
        booking.setBookingTime(LocalDateTime.now());
        booking.setShow(show);

        return bookingRepository.save(booking);

    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }



}
