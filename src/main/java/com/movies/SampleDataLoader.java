package com.movies;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.movies.model.Actor;
import com.movies.model.Genre;
import com.movies.model.Movie;
import com.movies.repository.ActorRepository;
import com.movies.repository.GenreRepository;
import com.movies.repository.MovieRepository;

/**
 * Loads sample data into the database at application startup (for development/testing).
 */
@Component
public class SampleDataLoader implements CommandLineRunner {

    private final ActorRepository actorRepo;
    private final GenreRepository genreRepo;
    private final MovieRepository movieRepo;

    public SampleDataLoader(ActorRepository actorRepo, GenreRepository genreRepo, MovieRepository movieRepo) {
        this.actorRepo = actorRepo;
        this.genreRepo = genreRepo;
        this.movieRepo = movieRepo;
    }

    @Override
    /**
     * Populates the database with sample genres, actors, and movies.
     * @param args command line arguments
     */
    public void run(String... args) {
        // Sample genres (10)
        Genre action = new Genre(); action.setName("Action");
        Genre drama = new Genre(); drama.setName("Drama");
        Genre comedy = new Genre(); comedy.setName("Comedy");
        Genre sciFi = new Genre(); sciFi.setName("Sci-Fi");
        Genre thriller = new Genre(); thriller.setName("Thriller");
        Genre romance = new Genre(); romance.setName("Romance");
        Genre horror = new Genre(); horror.setName("Horror");
        Genre fantasy = new Genre(); fantasy.setName("Fantasy");
        Genre documentary = new Genre(); documentary.setName("Documentary");
        Genre adventure = new Genre(); adventure.setName("Adventure");
        genreRepo.saveAll(Arrays.asList(action, drama, comedy, sciFi, thriller, romance, horror, fantasy, documentary, adventure));

        // Sample actors (30)
        Actor tomHanks = new Actor(); tomHanks.setName("Tom Hanks"); tomHanks.setBirthDate(LocalDate.of(1956, 7, 9));
        Actor merylStreep = new Actor(); merylStreep.setName("Meryl Streep"); merylStreep.setBirthDate(LocalDate.of(1949, 6, 22));
        Actor leonardoDiCaprio = new Actor(); leonardoDiCaprio.setName("Leonardo DiCaprio"); leonardoDiCaprio.setBirthDate(LocalDate.of(1974, 11, 11));
        Actor scarlettJohansson = new Actor(); scarlettJohansson.setName("Scarlett Johansson"); scarlettJohansson.setBirthDate(LocalDate.of(1984, 11, 22));
        Actor bradPitt = new Actor(); bradPitt.setName("Brad Pitt"); bradPitt.setBirthDate(LocalDate.of(1963, 12, 18));
        Actor angelinaJolie = new Actor(); angelinaJolie.setName("Angelina Jolie"); angelinaJolie.setBirthDate(LocalDate.of(1975, 6, 4));
        Actor morganFreeman = new Actor(); morganFreeman.setName("Morgan Freeman"); morganFreeman.setBirthDate(LocalDate.of(1937, 6, 1));
        Actor nataliePortman = new Actor(); nataliePortman.setName("Natalie Portman"); nataliePortman.setBirthDate(LocalDate.of(1981, 6, 9));
        Actor johnnyDepp = new Actor(); johnnyDepp.setName("Johnny Depp"); johnnyDepp.setBirthDate(LocalDate.of(1963, 6, 9));
        Actor emmaStone = new Actor(); emmaStone.setName("Emma Stone"); emmaStone.setBirthDate(LocalDate.of(1988, 11, 6));
        Actor robertDowneyJr = new Actor(); robertDowneyJr.setName("Robert Downey Jr."); robertDowneyJr.setBirthDate(LocalDate.of(1965, 4, 4));
        Actor chrisEvans = new Actor(); chrisEvans.setName("Chris Evans"); chrisEvans.setBirthDate(LocalDate.of(1981, 6, 13));
        Actor sandraBullock = new Actor(); sandraBullock.setName("Sandra Bullock"); sandraBullock.setBirthDate(LocalDate.of(1964, 7, 26));
        Actor mattDamon = new Actor(); mattDamon.setName("Matt Damon"); mattDamon.setBirthDate(LocalDate.of(1970, 10, 8));
        Actor juliaRoberts = new Actor(); juliaRoberts.setName("Julia Roberts"); juliaRoberts.setBirthDate(LocalDate.of(1967, 10, 28));
        Actor hughJackman = new Actor(); hughJackman.setName("Hugh Jackman"); hughJackman.setBirthDate(LocalDate.of(1968, 10, 12));
        Actor benAffleck = new Actor(); benAffleck.setName("Ben Affleck"); benAffleck.setBirthDate(LocalDate.of(1972, 8, 15));
        Actor cateBlanchett = new Actor(); cateBlanchett.setName("Cate Blanchett"); cateBlanchett.setBirthDate(LocalDate.of(1969, 5, 14));
        Actor tomCruise = new Actor(); tomCruise.setName("Tom Cruise"); tomCruise.setBirthDate(LocalDate.of(1962, 7, 3));
        Actor willSmith = new Actor(); willSmith.setName("Will Smith"); willSmith.setBirthDate(LocalDate.of(1968, 9, 25));
        Actor jenniferLawrence = new Actor(); jenniferLawrence.setName("Jennifer Lawrence"); jenniferLawrence.setBirthDate(LocalDate.of(1990, 8, 15));
        Actor chrisPratt = new Actor(); chrisPratt.setName("Chris Pratt"); chrisPratt.setBirthDate(LocalDate.of(1979, 6, 21));
        Actor amyAdams = new Actor(); amyAdams.setName("Amy Adams"); amyAdams.setBirthDate(LocalDate.of(1974, 8, 20));
        Actor markRuffalo = new Actor(); markRuffalo.setName("Mark Ruffalo"); markRuffalo.setBirthDate(LocalDate.of(1967, 11, 22));
        Actor galGadot = new Actor(); galGadot.setName("Gal Gadot"); galGadot.setBirthDate(LocalDate.of(1985, 4, 30));
        Actor dwayneJohnson = new Actor(); dwayneJohnson.setName("Dwayne Johnson"); dwayneJohnson.setBirthDate(LocalDate.of(1972, 5, 2));
        Actor keanuReeves = new Actor(); keanuReeves.setName("Keanu Reeves"); keanuReeves.setBirthDate(LocalDate.of(1964, 9, 2));
        Actor helenMirren = new Actor(); helenMirren.setName("Helen Mirren"); helenMirren.setBirthDate(LocalDate.of(1945, 7, 26));
        Actor michaelBJordan = new Actor(); michaelBJordan.setName("Michael B. Jordan"); michaelBJordan.setBirthDate(LocalDate.of(1987, 2, 9));
        Actor violaDavis = new Actor(); violaDavis.setName("Viola Davis"); violaDavis.setBirthDate(LocalDate.of(1965, 8, 11));
        actorRepo.saveAll(Arrays.asList(
            tomHanks, merylStreep, leonardoDiCaprio, scarlettJohansson, bradPitt, angelinaJolie, morganFreeman, nataliePortman,
            johnnyDepp, emmaStone, robertDowneyJr, chrisEvans, sandraBullock, mattDamon, juliaRoberts, hughJackman,
            benAffleck, cateBlanchett, tomCruise, willSmith, jenniferLawrence, chrisPratt, amyAdams, markRuffalo, galGadot,
            dwayneJohnson, keanuReeves, helenMirren, michaelBJordan, violaDavis
        ));

        // Sample movies (31)
        Movie inception = new Movie(); inception.setTitle("Inception"); inception.setReleaseYear(2010); inception.setDuration(148);
        inception.setGenres(Arrays.asList(action, sciFi, thriller));
        inception.setActors(Arrays.asList(leonardoDiCaprio, tomHanks));

        Movie titanic = new Movie(); titanic.setTitle("Titanic"); titanic.setReleaseYear(1997); titanic.setDuration(195);
        titanic.setGenres(Arrays.asList(drama, romance));
        titanic.setActors(Arrays.asList(leonardoDiCaprio, merylStreep));

        Movie avengers = new Movie(); avengers.setTitle("The Avengers"); avengers.setReleaseYear(2012); avengers.setDuration(143);
        avengers.setGenres(Arrays.asList(action, sciFi, fantasy));
        avengers.setActors(Arrays.asList(robertDowneyJr, chrisEvans, scarlettJohansson));

        Movie fightClub = new Movie(); fightClub.setTitle("Fight Club"); fightClub.setReleaseYear(1999); fightClub.setDuration(139);
        fightClub.setGenres(Arrays.asList(drama, thriller));
        fightClub.setActors(Arrays.asList(bradPitt, edwardNorton()));

        Movie shawshank = new Movie(); shawshank.setTitle("The Shawshank Redemption"); shawshank.setReleaseYear(1994); shawshank.setDuration(142);
        shawshank.setGenres(Arrays.asList(drama));
        shawshank.setActors(Arrays.asList(morganFreeman));

        Movie blackSwan = new Movie(); blackSwan.setTitle("Black Swan"); blackSwan.setReleaseYear(2010); blackSwan.setDuration(108);
        blackSwan.setGenres(Arrays.asList(drama, thriller));
        blackSwan.setActors(Arrays.asList(nataliePortman));

        Movie pirates = new Movie(); pirates.setTitle("Pirates of the Caribbean"); pirates.setReleaseYear(2003); pirates.setDuration(143);
        pirates.setGenres(Arrays.asList(adventure, fantasy));
        pirates.setActors(Arrays.asList(johnnyDepp));

        Movie laLaLand = new Movie(); laLaLand.setTitle("La La Land"); laLaLand.setReleaseYear(2016); laLaLand.setDuration(128);
        laLaLand.setGenres(Arrays.asList(romance, comedy));
        laLaLand.setActors(Arrays.asList(emmaStone));

        Movie ironMan = new Movie(); ironMan.setTitle("Iron Man"); ironMan.setReleaseYear(2008); ironMan.setDuration(126);
        ironMan.setGenres(Arrays.asList(action, sciFi));
        ironMan.setActors(Arrays.asList(robertDowneyJr));

        Movie gravity = new Movie(); gravity.setTitle("Gravity"); gravity.setReleaseYear(2013); gravity.setDuration(91);
        gravity.setGenres(Arrays.asList(sciFi, thriller));
        gravity.setActors(Arrays.asList(sandraBullock));

        Movie bourne = new Movie(); bourne.setTitle("The Bourne Identity"); bourne.setReleaseYear(2002); bourne.setDuration(119);
        bourne.setGenres(Arrays.asList(action, thriller));
        bourne.setActors(Arrays.asList(mattDamon));

        Movie prettyWoman = new Movie(); prettyWoman.setTitle("Pretty Woman"); prettyWoman.setReleaseYear(1990); prettyWoman.setDuration(119);
        prettyWoman.setGenres(Arrays.asList(romance, comedy));
        prettyWoman.setActors(Arrays.asList(juliaRoberts));

        Movie wolverine = new Movie(); wolverine.setTitle("The Wolverine"); wolverine.setReleaseYear(2013); wolverine.setDuration(126);
        wolverine.setGenres(Arrays.asList(action, fantasy));
        wolverine.setActors(Arrays.asList(hughJackman));

        Movie maleficent = new Movie(); maleficent.setTitle("Maleficent"); maleficent.setReleaseYear(2014); maleficent.setDuration(97);
        maleficent.setGenres(Arrays.asList(fantasy, adventure));
        maleficent.setActors(Arrays.asList(angelinaJolie));

        Movie ocean = new Movie(); ocean.setTitle("Ocean's Eleven"); ocean.setReleaseYear(2001); ocean.setDuration(116);
        ocean.setGenres(Arrays.asList(comedy, thriller));
        ocean.setActors(Arrays.asList(bradPitt, mattDamon));

        Movie nottingHill = new Movie(); nottingHill.setTitle("Notting Hill"); nottingHill.setReleaseYear(1999); nottingHill.setDuration(124);
        nottingHill.setGenres(Arrays.asList(romance, comedy));
        nottingHill.setActors(Arrays.asList(juliaRoberts));

        Movie joker = new Movie(); joker.setTitle("Joker"); joker.setReleaseYear(2019); joker.setDuration(122);
        joker.setGenres(Arrays.asList(drama, thriller));
        joker.setActors(Arrays.asList(joaquinPhoenix()));

        Movie forestGump = new Movie(); forestGump.setTitle("Forrest Gump"); forestGump.setReleaseYear(1994); forestGump.setDuration(142);
        forestGump.setGenres(Arrays.asList(drama, romance));
        forestGump.setActors(Arrays.asList(tomHanks));

        Movie runLolaRun = new Movie(); runLolaRun.setTitle("Run Lola Run"); runLolaRun.setReleaseYear(1998); runLolaRun.setDuration(81);
        runLolaRun.setGenres(Arrays.asList(action, thriller));
        runLolaRun.setActors(Arrays.asList(frankaPotente()));

        Movie matrix = new Movie(); matrix.setTitle("The Matrix"); matrix.setReleaseYear(1999); matrix.setDuration(136);
        matrix.setGenres(Arrays.asList(action, sciFi));
        matrix.setActors(Arrays.asList(keanuReeves, laurenceFishburne()));

        Movie wonderWoman = new Movie(); wonderWoman.setTitle("Wonder Woman"); wonderWoman.setReleaseYear(2017); wonderWoman.setDuration(141);
        wonderWoman.setGenres(Arrays.asList(action, fantasy));
        wonderWoman.setActors(Arrays.asList(galGadot));

        Movie missionImpossible = new Movie(); missionImpossible.setTitle("Mission: Impossible"); missionImpossible.setReleaseYear(1996); missionImpossible.setDuration(110);
        missionImpossible.setGenres(Arrays.asList(action, thriller));
        missionImpossible.setActors(Arrays.asList(tomCruise));

        Movie menInBlack = new Movie(); menInBlack.setTitle("Men in Black"); menInBlack.setReleaseYear(1997); menInBlack.setDuration(98);
        menInBlack.setGenres(Arrays.asList(comedy, sciFi));
        menInBlack.setActors(Arrays.asList(willSmith, tommyLeeJones()));

        Movie hungerGames = new Movie(); hungerGames.setTitle("The Hunger Games"); hungerGames.setReleaseYear(2012); hungerGames.setDuration(142);
        hungerGames.setGenres(Arrays.asList(action, sciFi));
        hungerGames.setActors(Arrays.asList(jenniferLawrence));

        Movie jurassicWorld = new Movie(); jurassicWorld.setTitle("Jurassic World"); jurassicWorld.setReleaseYear(2015); jurassicWorld.setDuration(124);
        jurassicWorld.setGenres(Arrays.asList(action, adventure));
        jurassicWorld.setActors(Arrays.asList(chrisPratt));

        Movie arrival = new Movie(); arrival.setTitle("Arrival"); arrival.setReleaseYear(2016); arrival.setDuration(116);
        arrival.setGenres(Arrays.asList(sciFi, drama));
        arrival.setActors(Arrays.asList(amyAdams));

        Movie spotlight = new Movie(); spotlight.setTitle("Spotlight"); spotlight.setReleaseYear(2015); spotlight.setDuration(129);
        spotlight.setGenres(Arrays.asList(drama));
        spotlight.setActors(Arrays.asList(markRuffalo));

        Movie jumanji = new Movie(); jumanji.setTitle("Jumanji: Welcome to the Jungle"); jumanji.setReleaseYear(2017); jumanji.setDuration(119);
        jumanji.setGenres(Arrays.asList(adventure, comedy));
        jumanji.setActors(Arrays.asList(dwayneJohnson));

        Movie red = new Movie(); red.setTitle("RED"); red.setReleaseYear(2010); red.setDuration(111);
        red.setGenres(Arrays.asList(action, comedy));
        red.setActors(Arrays.asList(helenMirren));

        Movie creed = new Movie(); creed.setTitle("Creed"); creed.setReleaseYear(2015); creed.setDuration(133);
        creed.setGenres(Arrays.asList(drama, action));
        creed.setActors(Arrays.asList(michaelBJordan));

        Movie fences = new Movie(); fences.setTitle("Fences"); fences.setReleaseYear(2016); fences.setDuration(139);
        fences.setGenres(Arrays.asList(drama));
        fences.setActors(Arrays.asList(violaDavis));

        movieRepo.saveAll(Arrays.asList(
            inception, titanic, avengers, fightClub, shawshank, blackSwan, pirates, laLaLand, ironMan, gravity,
            bourne, prettyWoman, wolverine, maleficent, ocean, nottingHill, joker, forestGump, runLolaRun,
            matrix, wonderWoman, missionImpossible, menInBlack, hungerGames, jurassicWorld, arrival, spotlight, jumanji, red, creed, fences
        ));

        // Set movies for actors (optional, for bidirectional mapping)
        tomHanks.setMovies(Arrays.asList(inception, forestGump));
        actorRepo.save(tomHanks);
    }

    // Helper actors for movies not in main list
    private Actor laurenceFishburne() {
        Actor a = new Actor();
        a.setName("Laurence Fishburne");
        a.setBirthDate(LocalDate.of(1961, 7, 30));
        return actorRepo.save(a);
    }
    private Actor tommyLeeJones() {
        Actor a = new Actor();
        a.setName("Tommy Lee Jones");
        a.setBirthDate(LocalDate.of(1946, 9, 15));
        return actorRepo.save(a);
    }
    private Actor edwardNorton() {
        Actor a = new Actor();
        a.setName("Edward Norton");
        a.setBirthDate(LocalDate.of(1969, 8, 18));
        return actorRepo.save(a);
    }
    private Actor joaquinPhoenix() {
        Actor a = new Actor();
        a.setName("Joaquin Phoenix");
        a.setBirthDate(LocalDate.of(1974, 10, 28));
        return actorRepo.save(a);
    }
    private Actor frankaPotente() {
        Actor a = new Actor();
        a.setName("Franka Potente");
        a.setBirthDate(LocalDate.of(1974, 7, 22));
        return actorRepo.save(a);
    }
}
