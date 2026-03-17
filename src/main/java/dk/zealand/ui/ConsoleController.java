package dk.zealand.ui;

import dk.zealand.domain.Movie;
import dk.zealand.usecase.CreateMovieUseCase;
import dk.zealand.usecase.GetAllMoviesUseCase;

import java.util.List;
import java.util.Scanner;

// UI-lag
// Denne klasse håndterer input/output i konsollen.
public class ConsoleController {

    private CreateMovieUseCase createMovieUseCase;
    private GetAllMoviesUseCase getAllMoviesUseCase;
    private Scanner scanner;

    public ConsoleController(CreateMovieUseCase createMovieUseCase,
                             GetAllMoviesUseCase getAllMoviesUseCase) {
        this.createMovieUseCase = createMovieUseCase;
        this.getAllMoviesUseCase = getAllMoviesUseCase;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Film menu ===");
            System.out.println("1. Opret film");
            System.out.println("2. Vis alle film");
            System.out.println("3. Afslut");
            System.out.print("Vælg: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                createMovie();
            } else if (choice.equals("2")) {
                showAllMovies();
            } else if (choice.equals("3")) {
                running = false;
                System.out.println("Programmet afsluttes.");
            } else {
                System.out.println("Ugyldigt valg.");
            }
        }
    }

    private void createMovie() {
        try {
            System.out.print("Indtast id: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Indtast titel: ");
            String title = scanner.nextLine();

            System.out.print("Indtast genre: ");
            String genre = scanner.nextLine();

            createMovieUseCase.execute(id, title, genre);

            System.out.println("Filmen blev gemt.");
        } catch (NumberFormatException e) {
            System.out.println("Id skal være et tal.");
        }
    }

    private void showAllMovies() {
        List<Movie> movies = getAllMoviesUseCase.execute();

        if (movies.isEmpty()) {
            System.out.println("Ingen film fundet.");
            return;
        }

        System.out.println("=== Alle film ===");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}