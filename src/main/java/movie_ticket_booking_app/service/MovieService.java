package movie_ticket_booking_app.service;

import movie_ticket_booking_app.model.Movie;
import movie_ticket_booking_app.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService{

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(Movie movie) {

        if (movie.getDurationMinutes() == null || movie.getDurationMinutes() >= 200) {
            throw new IllegalArgumentException("Movie duration must be less than 200 minutes");
        }

        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
}