Entity = selve objektet, fx en film
Use case = det systemet skal kunne gøre, fx oprette en film
Interface/UI = det brugeren ser, fx konsollen
Infrastructure = hvordan vi gemmer data, fx i en txt-fil
Det vigtigste i Clean Architecture er:
den inderste del skal ikke kende den yderste del
forretningslogik må ikke være afhængig af filsystem, database eller UI
derfor bruger vi et interface til repositor
*************

Domain
Her ligger de vigtigste objekter og regler.
Movie
MovieRepository interface
Use case
Her ligger det, programmet skal kunne gøre.
CreateMovieUseCase
GetAllMoviesUseCase
Infrastructure
Her ligger den konkrete tekniske løsning.
FileMovieRepository
gemmer og læser fra txt-fil
Ui
Her ligger konsollen.
ConsoleController


*********
CreateMovieUseCase kender kun MovieRepository som interface.
Den ved ikke, at data bliver gemt i en txt-fil.

Det er netop en vigtig pointe i Clean Architecture.