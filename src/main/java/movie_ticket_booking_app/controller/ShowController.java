package movie_ticket_booking_app.controller;

import movie_ticket_booking_app.model.Show;
import movie_ticket_booking_app.service.ShowService;
import org.springframework.web.bind.annotation.*;
import movie_ticket_booking_app.dto.ShowRequestDto;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {

        this.showService = showService;
    }
//    @PostMapping
//    public Show addShow(@RequestParam Long movieId,
//                        @RequestParam Long theatreId,
//                        @RequestBody Show show) {
//        return showService.addShow(movieId, theatreId, show);
//    }

    @PostMapping
    public Show addShow(@RequestBody ShowRequestDto request) {
        return showService.addShow(request);
    }

    @GetMapping
    public List<Show> getAllShows() {
        return showService.getAllShows();
    }

    @GetMapping("/movie/{movieId}")
    public List<Show> GetShowByMovieId(@PathVariable  Long movieId){

        return showService.GetShowByMovieId(movieId);

    }

    @GetMapping("/theatre/{theatreId}")
    public List<Show> GetShowByTheatreId(@PathVariable  Long theatreId){

        return showService.GetShowByTheatreId(theatreId);

    }





}