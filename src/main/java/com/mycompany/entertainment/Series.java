/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.entertainment;

/**
 *
 * @author Alexa
 */
import java.util.ArrayList;
import java.util.List;

public class Series extends Movie{

    private int numSeasons;
    private int episodesPerSeason;
    private int lastSeasonYear;

    public Series(String title, int yearOfFirstRelease, String genre, String countryOfProduction,
                  Person director, List<Person> actors, int numSeasons, int episodesPerSeason, int lastSeasonYear) {
        super(title, yearOfFirstRelease, genre, countryOfProduction, director, actors);
        this.id = generateId();
        this.title = title;
        this.yearOfFirstRelease = yearOfFirstRelease;
        this.genre = genre;
        this.countryOfProduction = countryOfProduction;
        this.director = director;
        this.actors = new ArrayList<>(actors);
        this.numSeasons = numSeasons;
        this.episodesPerSeason = episodesPerSeason;
        this.lastSeasonYear = lastSeasonYear;
    }

    public int getNumSeasons() {
        return numSeasons;
    }

    public void setNumSeasons(int numSeasons) {
        this.numSeasons = numSeasons;
    }

    public int getEpisodesPerSeason() {
        return episodesPerSeason;
    }

    public void setEpisodesPerSeason(int episodesPerSeason) {
        this.episodesPerSeason = episodesPerSeason;
    }

    public int getLastSeasonYear() {
        return lastSeasonYear;
    }

    public void setLastSeasonYear(int lastSeasonYear) {
        this.lastSeasonYear = lastSeasonYear;
    }

    public String getType() {
        if (numSeasons == 1) {
            return "Mini series";
        } else {
            return "Series";
        }
    }
}

