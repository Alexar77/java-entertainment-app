package com.mycompany.entertainment;

/**
 *
 * @author Alexa
 */
public class Person {
    private static int nextId = 1; // Every person gets the next number, so IDs never clash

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


    private static String generateId() {
        return String.format("%04d", nextId++);
    }
}
