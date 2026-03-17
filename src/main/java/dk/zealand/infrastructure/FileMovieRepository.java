package dk.zealand.infrastructure;

import dk.zealand.domain.Movie;
import dk.zealand.domain.MovieRepository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Infrastructure
// Denne klasse er den konkrete implementering af repository.
// Her bruger vi en txt-fil som "database".
public class FileMovieRepository implements MovieRepository {

    private String fileName;

    public FileMovieRepository(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void save(Movie movie) {
        // Gemmer én film som en linje i txt-filen
        // Format: id;title;genre
        try {
            FileWriter fileWriter = new FileWriter(fileName, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(movie.getId() + ";" + movie.getTitle() + ";" + movie.getGenre());
            bufferedWriter.newLine();

            bufferedWriter.close();
        } catch (IOException e) {
            System.out.println("Fejl ved skrivning til fil: " + e.getMessage());
        }
    }

    @Override
    public List<Movie> findAll() {
        List<Movie> movies = new ArrayList<>();

        File file = new File(fileName);

        // Hvis filen ikke findes endnu, returnerer vi bare en tom liste
        if (!file.exists()) {
            return movies;
        }

        try {
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line = bufferedReader.readLine();

            while (line != null) {
                String[] parts = line.split(";");

                // Vi forventer: id;title;genre
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String genre = parts[2];

                    // Her opretter vi igen objekter ud fra data i filen
                    Movie movie = new Movie(id, title, genre);
                    movies.add(movie);
                }

                line = bufferedReader.readLine();
            }

            bufferedReader.close();
        } catch (IOException e) {
            System.out.println("Fejl ved læsning af fil: " + e.getMessage());
        }

        return movies;
    }
}