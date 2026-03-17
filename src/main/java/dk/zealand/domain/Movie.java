package dk.zealand.domain;

// Entity
// Denne klasse repræsenterer selve domæneobjektet.
// Her har vi en film med id, titel og genre.
public class Movie {
    private int id;
    private String title;
    private String genre;

    public Movie(int id, String title, String genre) {
        this.id = id;
        this.title = title;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "Id: " + id + ", titel: " + title + ", genre: " + genre;
    }
}