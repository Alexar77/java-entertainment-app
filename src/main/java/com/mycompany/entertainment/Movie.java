package com.mycompany.entertainment;

/**
 *
 * @author Alexa
 */
import java.util.List;
import java.util.ArrayList;

public class Movie {
    private static int nextId = 1; // Every movie and series gets the next number, so IDs never clash

    protected int id;
    protected String title;
    protected int yearOfFirstRelease;
    protected String genre;
    protected String countryOfProduction;
    protected Person director;
    protected List<Person> actors;


    public Movie(String title, int yearOfFirstRelease, String genre, String countryOfProduction,
                Person director, List<Person> actors ) {
        this.id = generateId();
        this.title = title;
        this.yearOfFirstRelease = yearOfFirstRelease;
        this.genre = genre;
        this.countryOfProduction = countryOfProduction;
        this.director = director;
        this.actors = new ArrayList<>(actors);

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYearOfFirstRelease() {
        return yearOfFirstRelease;
    }

    public String getGenre() {
        return genre;
    }

    public Person getDirector() {
        return director;
    }

    public List<Person> getActors() {
        return actors;
    }


    private static int generateId() {
        return nextId++;
    }

    public void addActor(Person actor) {
        actors.add(actor);
    }
}
