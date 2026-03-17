package dk.zealand.usecase;

import dk.zealand.domain.Movie;
import dk.zealand.domain.MovieRepository;

// Use case
// Denne klasse beskriver handlingen: opret en film.
public class CreateMovieUseCase {

    private MovieRepository movieRepository;

    public CreateMovieUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public void execute(int id, String title, String genre) {
        // Her opretter vi selve objektet
        Movie movie = new Movie(id, title, genre);

        // Use casen gemmer filmen via repository-interface
        movieRepository.save(movie);
    }
}