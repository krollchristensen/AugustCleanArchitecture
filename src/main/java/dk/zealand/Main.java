package dk.zealand;

import dk.zealand.domain.MovieRepository;
import dk.zealand.infrastructure.FileMovieRepository;
import dk.zealand.ui.ConsoleController;
import dk.zealand.usecase.CreateMovieUseCase;
import dk.zealand.usecase.GetAllMoviesUseCase;

// Main samler hele programmet.
// Her "kobler" vi lagene sammen.
public class Main {
    public static void main(String[] args) {

        // Infrastructure
        MovieRepository movieRepository = new FileMovieRepository("movies.txt");

        // Use cases
        CreateMovieUseCase createMovieUseCase = new CreateMovieUseCase(movieRepository);
        GetAllMoviesUseCase getAllMoviesUseCase = new GetAllMoviesUseCase(movieRepository);

        // UI
        ConsoleController consoleController = new ConsoleController(
                createMovieUseCase,
                getAllMoviesUseCase
        );

        // Start program
        consoleController.start();
    }
}