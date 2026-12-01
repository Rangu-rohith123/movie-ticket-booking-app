package movie_ticket_booking_app.service;

import movie_ticket_booking_app.model.Movie;
import movie_ticket_booking_app.model.Show;
import movie_ticket_booking_app.model.Theatre;
import movie_ticket_booking_app.repository.MovieRepository;
import movie_ticket_booking_app.repository.ShowRepository;
import movie_ticket_booking_app.repository.TheatreRepository;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class ShowService {

   private final MovieRepository movieRepository;
    private final  ShowRepository showRepository;
    private final TheatreRepository theatreRepository;

    public ShowService(MovieRepository movieRepository, ShowRepository showRepository, TheatreRepository theatreRepository){

        this.movieRepository = movieRepository;
        this.showRepository = showRepository;
        this.theatreRepository = theatreRepository;
    }



    public Show addShow(Long movieId,Long theatreId, Show show){
        Movie movie=movieRepository.findById(movieId).orElseThrow(()-> new RuntimeException("Movie not found with id: " + movieId));
        Theatre theatre=theatreRepository.findById(theatreId).orElseThrow(() -> new RuntimeException("Theatre not found with id: " + theatreId));

        show.setMovie(movie);
        show.setTheatre(theatre);

        return showRepository.save(show);
    }


    public List<Show> getAllShows() {
        return showRepository.findAll();
    }


    public List<Show> GetShowByMovieId(Long movieId){

        

        return showRepository.findByMovieId(movieId);

    }

    public List<Show> GetShowByTheatreId(Long theatreId){
        return showRepository.findByTheatreId(theatreId);
    }


}
