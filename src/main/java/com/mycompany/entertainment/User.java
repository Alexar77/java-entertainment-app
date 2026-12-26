/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.entertainment;

/**
 *
 * @author Alexa
 */
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class User {
    private  String fullName;
    private  String email;
    private  String password;
    private  Map<String, Integer> ratings; // Key: entertainment id, Value: user rating
    private  List<Person> favoriteActors; // List of favorite actors
    private  List<Person> favoriteDirectors; // List of favorite directors

    public User(String fullName, String email, String password) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.ratings = new HashMap<>();
        this.favoriteActors = new ArrayList<>();
        this.favoriteDirectors = new ArrayList<>();
    }

    public String getFullName() {
        return fullName;
    }


    public String getEmail() {
        return email;
    }


    public String getPassword() {
        return password;
    }


    public Map<String, Integer> getRatings() {
        return ratings;
    }


    public List<Person> getFavoriteActors() {
        return favoriteActors;
    }


    public List<Person> getFavoriteDirectors() {
        return favoriteDirectors;
    }


    public void addFavoriteActor(Person actor) {
        this.favoriteActors.add(actor);
    }

    public void addFavoriteDirector(Person director) {
        this.favoriteDirectors.add(director);
    }


    public int getRatingForShow(String showId) {
        return this.ratings.getOrDefault(showId, -1);
    }
}
