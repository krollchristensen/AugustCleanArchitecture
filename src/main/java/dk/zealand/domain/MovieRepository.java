package dk.zealand.domain;

import java.util.List;

// Interface til lagring af film.
// Domain/use case kender kun dette interface.
// Den kender IKKE den konkrete implementering.
public interface MovieRepository {
    void save(Movie movie);
    List<Movie> findAll();
}

//interfacet skal ligge dér, hvor behovet opstår//
//implementeringen skal ligge dér, hvor teknikken findes
//Hvorfor det er godt
//CreateMovieUseCase afhænger af MovieRepository
//FileMovieRepository afhænger også af MovieRepository
//Så pilen peger indad, og det passer med Clean Architecture.