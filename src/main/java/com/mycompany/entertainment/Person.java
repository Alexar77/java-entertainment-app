/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.entertainment;

/**
 *
 * @author Alexa
 */
import java.util.Random;
public class Person {

    private  String id;
    private  String fullName;
    private  String dateOfBirth;
    private  String countryOfBirth;
    private  String website;

    public Person(String fullName, String dateOfBirth, String countryOfBirth, String website) {
        this.id = generateId();
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.countryOfBirth = countryOfBirth;
        this.website = website;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }


    private String generateId() {
        Random random = new Random();
        int randomNumber = random.nextInt(10000) + 1;
        return String.format("%04d", randomNumber);
    }
}
