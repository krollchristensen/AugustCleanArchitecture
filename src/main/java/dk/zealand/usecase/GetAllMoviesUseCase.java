package dk.zealand.usecase;

import dk.zealand.domain.Movie;
import dk.zealand.domain.MovieRepository;

import java.util.List;

// Use case
// Denne klasse beskriver handlingen: hent alle film.
public class GetAllMoviesUseCase {

    private MovieRepository movieRepository;

    public GetAllMoviesUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> execute() {
        return movieRepository.findAll();
    }
}