/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.entertainment;

/**
 *
 * @author Alexa
 */
import java.util.*;
import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;


import java.util.*;
import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;


public class EntertainmentApp {
    private static  List<Movie> movies = new ArrayList<>();

    private static  List<Series> serie = new ArrayList<>();
    private static  Map<String, Person> persons = new HashMap<>();
    private static  Scanner scanner = new Scanner(System.in);

    private static  Map<String, User> users = new HashMap<>(); // Key: email, Value: User object


    public static void main(String[] args) {


        // The following functions register the predefined movies, series and actors to the application
        registerFamousActors();
        registerFamousMovies();
        registerFamousSeries();

        // The application will keep running until the user decides to exit
        boolean running = true;
        while (running) {
            // Display main menu options
            System.out.println("\nJava Entertainment Application");
            System.out.println("1. Show Registration");
            System.out.println("2. Show Update");
            System.out.println("3. Search for information and evaluation.");
            System.out.println("4. Search for information and Favorite actor/director");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = getValidNumber(1,5);

            // Different actions based on the user's choice in the main menu
            switch (choice) {
                case 1 -> {
                    // User wants to register new movie or series
                    System.out.println("1. Movie Registration");
                    System.out.println("2. Mini Series/Series Registration");
                    System.out.print("Enter your choice: ");
                    int RegistrationChoice = getValidNumber(1, 2);
                    if (RegistrationChoice == 1) {
                        registerMovie();
                    } else if (RegistrationChoice == 2) {
                        registerSeries();
                    }
                }
                case 2 -> updateShow(); // User wants to update show details
                case 3 -> {
                    // User wants to search for shows or view ratings
                    System.out.println("1. Search for Shows");
                    System.out.println("2. Rate Shows or View Personal Ratings after login");
                    System.out.println("3. View all the Ratings");
                    System.out.print("Enter your choice: ");
                    int choice2 = getValidNumber(1, 3);
                    switch (choice2) {
                        case 1 -> {
                            System.out.print("Enter the Title or the year of first release of the Show: ");
                            String idOrYear = getInput();
                            List<Movie> foundMovies = findMoviesByTitleOrYearOfFirstRelease(idOrYear);
                            List<Series> foundSeries = findSeriesByTitleOrYearOfFirstRelease(idOrYear);
                            if (!foundMovies.isEmpty()) {
                                System.out.println("Movies Found:");
                                for (Movie movie : foundMovies) {
                                    System.out.println("Unique identification code: " + movie.getId());
                                    System.out.println("Title: " + movie.getTitle());
                                    System.out.println("Year of release: " + movie.getYearOfFirstRelease());
                                    System.out.println("Type: Movie");
                                    System.out.println("Genre: " + movie.getGenre());
                                    System.out.println("Director: " + movie.getDirector().getFullName());
                                    Double averageRating = calculateAverageRatingForShow(movie.getTitle());
                                    if (averageRating!= null) {
                                        System.out.println("Average rating : " + calculateAverageRatingForShow(movie.getTitle()));
                                    } else{
                                        System.out.println("Average rating : Not rated yet ");
                                    }
                                }
                            } else {
                                System.out.println("No movies found with the given ID or year of first release.");
                            }
                            if (!foundSeries.isEmpty()) {
                                System.out.println("Series Found:");
                                for (Series series : foundSeries) {
                                    System.out.println("Unique identification code: " + series.getId());
                                    System.out.println("Title: " + series.getTitle());
                                    System.out.println("Year of release: " + series.getYearOfFirstRelease());
                                    System.out.println("Type: " + series.getType());
                                    System.out.println("Genre: " + series.getGenre());
                                    System.out.println("Director: " + series.getDirector().getFullName());
                                    Double averageRating = calculateAverageRatingForShow(series.getTitle());
                                    if (averageRating!= null) {
                                        System.out.println("Average rating : " + calculateAverageRatingForShow(series.getTitle()));
                                    } else{
                                        System.out.println("Average rating : Not rated yet ");
                                    }
                                    System.out.println("Number of Seasons: " + series.getNumSeasons());
                                    System.out.println("Year of Last Season: " + (series.getLastSeasonYear() == 0 ? "Ongoing" : series.getLastSeasonYear()));
                                }
                            } else {
                                System.out.println("No series found with the given ID or year of first release.");

                            }
                        }
                        case 2 -> {
                            boolean running2 = true;
                            while (running2) {
                                System.out.println("1. Login ");
                                System.out.println("2. Register");
                                System.out.println("3. Exit");
                                System.out.print("Enter your choice: ");
                                int choice3 = getValidNumber(1, 3);
                                switch (choice3) {
                                    case 1 -> {
                                        User user = loginUser();
                                        if (user != null) {

                                            boolean running3 = true;
                                            while (running3) {
                                                System.out.println("1. Rate show ");
                                                System.out.println("2. View all the shows that you rated");
                                                System.out.println("3. Exit");
                                                System.out.print("Enter your choice: ");
                                                int choice4 = getValidNumber(1, 3);

                                                switch (choice4) {
                                                    case 1 -> submitRating(user);
                                                    case 2 -> viewRatings(user);
                                                    case 3 -> {
                                                        running3 = false;
                                                        running2 = false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    case 2 -> registerUser();
                                    case 3 -> running2 = false;
                                }
                            }
                        }
                        case 3 -> printAllRatingsWithTitles();
                    }
                }
                case 4 -> {
                    // User wants to search for a person or manage their favorite actors/directors
                    boolean running4 = true;
                    while (running4) {
                        System.out.println("1. Search for an actor or director");
                        System.out.println("2. Explore Highest and Lowest Average Ratings for Shows featuring the Actor/Director.");
                        System.out.println("3. Add an Actor/Director to Favorites or View Your Favorite Actors/Directors after Login.");
                        System.out.println("4. Exit");
                        System.out.print("Enter your choice: ");
                        int choice5 = getValidNumber(1,4);
                        switch (choice5) {
                            case 1 -> searchPersonByFullName();
                            case 2 -> printHighestAndLowestRatedShowsForPerson();
                            case 3 ->{
                                boolean running6 = true;
                                while (running6) {
                                    System.out.println("1. Login ");
                                    System.out.println("2. Register");
                                    System.out.println("3. Exit");
                                    System.out.print("Enter your choice: ");
                                    int choice6 = getValidNumber(1, 3);
                                    switch (choice6) {
                                        case 1 -> {
                                            User user = loginUser();
                                            if (user != null) {

                                                boolean running7 = true;
                                                while (running7) {
                                                    System.out.println("1. Add an Actor/Director to Favorites ");
                                                    System.out.println("2. View Your Favorite Actors/Directors");
                                                    System.out.println("3. Exit");
                                                    System.out.print("Enter your choice: ");
                                                    int choice4 = getValidNumber(1, 3);

                                                    switch (choice4) {
                                                        case 1 -> addFavoritePerson(user);
                                                        case 2 -> viewFavoritePerson(user);
                                                        case 3 -> {
                                                            running7 = false;
                                                            running6 = false;
                                                            running4 = false;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        case 2 -> registerUser();
                                        case 3 -> running6 = false;
                                    }
                                }
                            }
                            case 4 -> running4 = false;
                        }
                    }
                }
                case 5 ->{
                    // User chose to exit the program
                    running = false;
                    System.out.println("Exiting the program. Goodbye!");
                }
            }
        }
    }

    // Function for returning a string of genres
    public static String chooseGenre() {
        Map<Integer, String> genreMap = new HashMap<>();
        genreMap.put(1, "Drama");
        genreMap.put(2, "Comedy");
        genreMap.put(3, "Thriller");
        genreMap.put(4, "Romantic");
        genreMap.put(5, "Horror");
        genreMap.put(6, "Sci-Fi");
        genreMap.put(7, "Crime");

        // Use HashSet to store selected genres, ensuring no duplicates
        HashSet<String> selectedGenres = new HashSet<>();
        int genreChoice;

        do {
            System.out.println("Choose the genre " + (selectedGenres.size() + 1) + ":");
            for (Map.Entry<Integer, String> entry : genreMap.entrySet()) {
                if (!selectedGenres.contains(entry.getValue())) { // only print genres not selected yet
                    System.out.println(entry.getKey() + ". " + entry.getValue());
                }
            }
            System.out.println("8. Done selecting genres");

            System.out.print("Enter your choice: ");
            // Ensure a valid number is selected within the range 1-8
            genreChoice = getValidNumber(1, 8);

            // If the choice is within the genreMap range and hasn't been selected before, add to selectedGenres
            if (genreMap.containsKey(genreChoice) && !selectedGenres.contains(genreMap.get(genreChoice))) {
                selectedGenres.add(genreMap.get(genreChoice));
                System.out.println("You have chosen the genres: " + String.join(", ", selectedGenres));
            }
            // Once 3 genres have been selected, break the loop
            if (selectedGenres.size() == 3) {
                break;
            }
        } while (genreChoice != 8);

        // User can't exit without selecting at least one genre
        if (selectedGenres.isEmpty()) {
            System.out.println("You must choose at least one genre.");
            return chooseGenre();
        }

        // Join the selected genres into a string and return it
        return String.join(", ", selectedGenres);
    }


    // Function for registering a new movie in the system
    private static void registerMovie() {
        // Start movie registration process, user prompt
        System.out.println("\nMovie Registration:");

        // Ask for movie details
        System.out.print("Enter the title: ");
        // Store user input for movie title
        String title = getInput();

        System.out.print("Enter the year of first release: ");
        // Validate and store user input for movie's year of first release
        int yearOfFirstRelease = getValidNumber(1800,2030);

        // Store user input for movie genre
        String genre = chooseGenre();

        System.out.print("Enter the country of production: ");
        // Store user input for movie's country of production
        String countryOfProduction = getInput();

        // Call function to register a person and assign it as the movie director
        Person director = registerPerson();
        // Initialize the list of actors for the movie
        List<Person> actors = new ArrayList<>();

        // Ask for the number of actors in the movie
        System.out.print("Enter the number of actors: ");
        int numActors = getValidNumber(1,10);

        // Loop for registering all actors
        for (int i = 1; i <= numActors; i++) {
            Person actor = registerPerson(); // Call function to register an actor
            actors.add(actor); // Add registered actor to the list of actors
        }

        // Create the movie object with all the details
        Movie movie = new Movie(title, yearOfFirstRelease, genre, countryOfProduction,
                director, actors);
        movies.add(movie); // Add movie to the list of movies

        // Show the movie registration success message
        System.out.println("\nMovie registered successfully!");
        System.out.println("Unique identification code: " + movie.getId());
        System.out.println("Title: " + movie.getTitle());
        System.out.println("Type: Movie");
        System.out.println("Genre: " + movie.getGenre());
        System.out.println("Director: " + movie.getDirector().getFullName());
    }


    // Function for registering a new series in the system
    private static void registerSeries() {
        // Start series registration process, user prompt
        System.out.println("\nMini Series/Series Registration:");

        // Ask for series details
        System.out.print("Enter the title: ");
        // Store user input for series title
        String title = getInput();

        System.out.print("Enter the year of first release: ");
        // Validate and store user input for series' year of first release
        int yearOfFirstRelease = getValidNumber(1800,2030);

        System.out.println("Enter the genre: ");
        // Store user input for series genre
        String genre = chooseGenre();

        System.out.print("Enter the country of production: ");
        // Store user input for series' country of production
        String countryOfProduction = getInput();

        // Call function to register a person and assign it as the series director
        Person director = registerPerson();
        // Initialize the list of actors for the series
        List<Person> actors = new ArrayList<>();

        // Ask for the number of actors in the series
        System.out.print("Enter the number of actors: ");
        int numActors = getValidNumber(1,10);

        // Loop for registering all actors
        for (int i = 1; i <= numActors; i++) {
            Person actor = registerPerson(); // Call function to register an actor
            actors.add(actor); // Add registered actor to the list of actors
        }

        // Ask for the series specific details
        System.out.print("Enter the number of seasons: ");
        int numSeasons = getValidNumber(1,100);

        System.out.print("Enter the number of episodes per season: ");
        int episodesPerSeason = getValidNumber(1,1000);

        System.out.print("Enter the year of the last season (or enter 0 if ongoing): ");
        int lastSeasonYear = getValidNumber(0,2030);

        // Create the series object with all the details
        Series series = new Series(title, yearOfFirstRelease, genre, countryOfProduction,
                director, actors, numSeasons, episodesPerSeason, lastSeasonYear);
        serie.add(series); // Add series to the list of series

        // Show the series registration success message
        System.out.println("\nSeries registered successfully!");
        System.out.println("Unique identification code: " + series.getId());
        System.out.println("Title: " + series.getTitle());
        System.out.println("Type: " + series.getType());
        System.out.println("Genre: " + series.getGenre());
        System.out.println("Director: " + series.getDirector().getFullName());
    }

    // The updateShow function allows for the updating of a TV Series object in the system
    private static void updateShow() {
        // Notify the user that the Show Update process has started
        System.out.println("\nShow Update:");

        // Prompt the user to enter the title or identification code of the Show
        System.out.print("Enter the title or identification code of the Show: ");
        String searchKey = getInput();

        // Look for the Series by its title or id
        Series series = findSeriesByTitleOrId(searchKey);
        // If the series is found in the system
        if (series != null) {
            // Display the details of the series
            System.out.println("Series found:");
            // Print the title, type, genre, director, actors, number of seasons, episodes per season, and year of last season
            System.out.println("Title: " + series.getTitle());
            System.out.println("Type: " + series.getType());
            System.out.println("Genre: " + series.getGenre());
            System.out.println("Director: " + series.getDirector().getFullName());
            System.out.println("Actors: " + series.getActors().stream().map(Person::getFullName).collect(Collectors.joining(", ")));
            System.out.println("Number of Seasons: " + series.getNumSeasons());
            System.out.println("Number of Episodes per Season: " + series.getEpisodesPerSeason());
            System.out.println("Year of Last Season: " + (series.getLastSeasonYear() == 0 ? "Ongoing" : series.getLastSeasonYear()));

            // Prompt the user to enter the new number of seasons, or -1 or 0 to skip this step
            System.out.print("\nEnter the new number of seasons (or enter -1 or 0 to skip): ");


            int numSeasons = getValidNumber(-1, 100);

            // If the user didn't choose to skip (entered a number other than -1 or 0), update the number of seasons
            if (numSeasons != -1 && numSeasons != 0) {
                series.setNumSeasons(numSeasons);
                System.out.println("Number of seasons updated successfully.");
            }

            // If there are seasons in the series
            if (series.getNumSeasons() > 0) {
                // Prompt the user to enter the new number of episodes per season, or -1 or 0 to skip this step
                System.out.print("Enter the new number of episodes per season (or enter -1 or 0 to skip): ");
                int episodesPerSeason = getValidNumber(-1,1000);

                // If the user didn't choose to skip (entered a number other than -1 or 0), update the number of episodes per season
                if (episodesPerSeason != -1 && episodesPerSeason != 0) {
                    series.setEpisodesPerSeason(episodesPerSeason);
                    System.out.println("Number of episodes per season updated successfully.");
                }

                // Prompt the user to enter the new year of the last season, "-" for ongoing, or -1 to skip this step
                System.out.print("Enter the new year of the last season (or enter - if ongoing) (or enter -1 to skip): ");
                String lastSeasonYearStr = getInput();
                int lastSeasonYear;

                // Determine what the user input for the year of the last season and process accordingly
                if (lastSeasonYearStr.equals("-1")) {
                    lastSeasonYear = series.getLastSeasonYear();
                } else if (lastSeasonYearStr.equals("-")) {
                    lastSeasonYear = 0;
                    System.out.println("Year of the last season updated successfully.");
                } else {
                    lastSeasonYear = Integer.parseInt(lastSeasonYearStr);
                    System.out.println("Year of the last season updated successfully.");
                }

                // Update the year of the last season
                series.setLastSeasonYear(lastSeasonYear);
            }

            // Prompt the user if they want to add actors to the series
            System.out.print("Do you want to add actors? (yes/no): ");
            String addActorsChoice = getInput();

            // If the user chose to add actors
            if (addActorsChoice.equalsIgnoreCase("yes")) {
                // Prompt the user to enter the number of actors to add
                System.out.print("Enter the number of actors to add: ");
                int numActors = getValidNumber(1,10);

                // For each actor the user wants to add
                for (int i = 1; i <= numActors; i++) {
                    // Register the person as an actor
                    Person actor = registerPerson();
                    // Add the actor to the series
                    series.addActor(actor);
                }
            }

            // Notify the user that the update of the series has been completed
            System.out.println("series update completed.");
        } else {
            // If the series was not found, notify the user
            System.out.println("No series found with the given title or identification code.");
        }
    }

    // The registerPerson function allows for the registration of a Person object in the system
    private static Person registerPerson() {
        // Notify the user that the Person registration process has started
        System.out.println("\n" + "Person registration:");

        // Prompt the user to enter the full name of the person
        System.out.print("Enter the full name: ");
        String fullName = getInput();
        Person person = persons.get(fullName);

        // If the person already exists in the system
        if (person != null) {
            // Notify the user that a person with the same name already exists
            System.out.println("Person with the same name already exists in the system.");
        } else {
            // Prompt the user to enter the date of birth, country of birth, and website of the person
            System.out.print("Enter the date of birth: ");
            String dateOfBirth = getInput();
            System.out.print("Enter the country of birth: ");
            String countryOfBirth = getInput();
            System.out.print("Enter the website (if its not available enter -): ");
            String website = getInput();

            // Create a new Person object with the details entered by the user
            person = new Person(fullName, dateOfBirth, countryOfBirth, website);
            // Add the person to the persons map
            persons.put(fullName, person);

            // Notify the user that the person has been registered successfully and display their unique identification number
            System.out.println("Person registered successfully!");
            System.out.println("Unique identification number: " + person.getId());
        }
        // Return the person object
        return person;
    }

    // Function to find a movie in the system by its title or id
    private static Movie findMovieByTitleOrId(String searchKey) {
        // Loop through all the movies in the system
        for (Movie movie : movies) {
            // If the title or id of the current movie matches the searchKey
            if (movie.getTitle().equalsIgnoreCase(searchKey) || String.valueOf(movie.getId()).equalsIgnoreCase(searchKey)) {
                // Return the found movie
                return movie;
            }
        }
        // If no movie was found, return null
        return null;
    }

    // Function to find a list of movies by their title or year of first release
    private static List<Movie> findMoviesByTitleOrYearOfFirstRelease(String TitleOrYear) {
        // List to store the found movies
        List<Movie> foundMovies = new ArrayList<>();
        // Loop through all the movies
        for (Movie movie : movies) {
            // If the title or year of first release of the current movie matches the searchKey
            if (movie.getTitle().equalsIgnoreCase(TitleOrYear) ||
                    String.valueOf(movie.getYearOfFirstRelease()).equalsIgnoreCase(TitleOrYear)) {
                // Add the movie to the list of found movies
                foundMovies.add(movie);
            }
        }
        // Return the list of found movies
        return foundMovies;
    }

    // Function to find a list of series by their title or year of first release
    private static List<Series> findSeriesByTitleOrYearOfFirstRelease(String TitleOrYear) {
        // List to store the found series
        List<Series> foundSeries = new ArrayList<>();
        // Loop through all the series
        for (Series series : serie) {
            // If the title or year of first release of the current series matches the searchKey
            if (series.getTitle().equalsIgnoreCase(TitleOrYear) ||
                    String.valueOf(series.getYearOfFirstRelease()).equalsIgnoreCase(TitleOrYear)) {
                // Add the series to the list of found series
                foundSeries.add(series);
            }
        }
        // Return the list of found series
        return foundSeries;
    }

    // Function to find a series by its title or id
    private static Series findSeriesByTitleOrId(String searchKey) {
        // Loop through all the series
        for (Series series : serie) {
            // If the title or id of the current series matches the searchKey
            if (series.getTitle().equalsIgnoreCase(searchKey) || String.valueOf(series.getId()).equalsIgnoreCase(searchKey)) {
                // Return the found series
                return series;
            }
        }
        // If no series was found, return null
        return null;
    }

    // Function to get a valid integer input from the user within a specified range
    private static int getValidNumber(int min, int max) {
        // Initialize number and validity flag
        int number = 0;
        boolean isValid = false;

        // Loop until a valid number is entered
        while (!isValid) {
            // If the next input is an integer
            if (scanner.hasNextInt()) {
                // Read the integer
                number = scanner.nextInt();
                // Consume the newline character
                scanner.nextLine();

                // If the number is within the valid range
                if (number >= min && number <= max) {
                    // Set validity flag to true
                    isValid = true;
                } else {
                    // Print error message and prompt for a valid number
                    System.out.println("Number is not within the valid range.");
                    System.out.print("Enter a number between " + min + " and " + max + ": ");
                }
            } else {
                // If the next input is not an integer, consume the input and print error message
                scanner.nextLine();
                System.out.print("Invalid input. Please enter a valid integer between " + min + " and " + max + ": ");
            }
        }
        // Return the valid number
        return number;
    }

    // Function to get a valid string input from the user
    public static String getInput() {
        String input;

        do {
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Empty strings are not allowed, please try again.");
            }
        } while (input.isEmpty());

        return input;
    }

    // Function to register a new user
    private static void registerUser() {
        // Print header message
        System.out.println("\nUser Registration");
        // Prompt for and read the full name, email, and password of the new user
        System.out.print("Enter full name: ");
        String fullName = getInput();
        System.out.print("Enter email: ");
        String email = getInput();
        System.out.print("Enter password: ");
        String password = getInput();

        // Check if user with the same fullName or email already exists
        boolean userExists = false;
        for (User user : users.values()) {
            if (user.getFullName().equalsIgnoreCase(fullName) || user.getEmail().equalsIgnoreCase(email)) {
                userExists = true;
                break;
            }
        }

        if (userExists) {
            System.out.println("User registration failed: a user with this full name or email already exists.");
        } else {
            // Create a new User object and add it to the system
            User user = new User(fullName, email, password);
            users.put(email, user);

            // Print success message and the details of the new user
            System.out.println("\nUser registered successfully!");
            System.out.println("Full Name: " + user.getFullName());
            System.out.println("Email: " + user.getEmail());
        }
    }


    // Function to log in a user
    private static User loginUser() {
        // Print header message
        System.out.println("\nUser Login");
        // Prompt for and read the email and password of the user
        System.out.print("Enter email: ");
        String email = getInput();
        System.out.print("Enter password: ");
        String password = getInput();

        // Try to get the User object with the entered email
        User user = users.get(email);
        // If a user with the entered email exists and the entered password matches the user's password
        if (user != null && user.getPassword().equals(password)) {
            // Print success message and return the logged-in user
            System.out.println("Login successful!");
            return user;
        } else {
            // If the entered email or password is incorrect, print error message and return null
            System.out.println("Invalid email or password. Please try again.");
            return null;
        }
    }

    // Function to submit a rating for a movie or series by a user
    private static void submitRating(User user) {
        System.out.println("\nSubmit Rating:");

        // Prompt the user to enter the title or ID of the movie or series to rate
        System.out.print("Enter movie or series title or ID: ");
        String searchKey = getInput();

        // Try to find a movie in the system with the given title or ID
        Movie movie = findMovieByTitleOrId(searchKey);

        // If a movie wasn't found, try to find a series with the given title or ID
        Series series = (movie == null) ? findSeriesByTitleOrId(searchKey) : null;

        // If a movie or a series was found
        if (movie != null || series != null) {
            String title = (movie != null) ? movie.getTitle() : series.getTitle();
            System.out.println("You are rating the " + ((movie != null) ? "movie: " : "series: ") + title);

            // Ask for the user's rating for the movie or series
            System.out.print("Enter rating (1-10): ");
            int rating = getValidNumber(1,10);

            // Create a Rating object and add it to the list of ratings
            String id = (movie != null) ? String.valueOf(movie.getId()) : String.valueOf(series.getId());
            user.getRatings().put(id, rating);

            System.out.println("Rating submitted successfully!");
        } else {
            // If neither a movie nor a series was found, print an error message
            System.out.println("Movie or series not found. Please try again with a valid title or ID.");
        }
    }

    // Function to view all ratings submitted by a user
    private static void viewRatings(User user) {
        // Get all ratings submitted by the user
        Map<String, Integer> userRatings = user.getRatings();

        // If the user hasn't submitted any ratings yet, print a message and return
        if(userRatings.isEmpty()) {
            System.out.println("\n" + user.getFullName() + " hasn't rated any shows yet.");
            return;
        }

        // Print the user's ratings
        System.out.println("\n" + user.getFullName() + "'s Ratings:");
        for (Map.Entry<String, Integer> entry : userRatings.entrySet()) {
            // Find the movie or series with the ID of the current rating
            Movie movie = findMovieByTitleOrId(entry.getKey());
            Series series = (movie == null) ? findSeriesByTitleOrId(entry.getKey()) : null;

            // If a movie or series was found, print its title and the user's rating for it
            if (movie != null || series != null) {
                String title = (movie != null) ? movie.getTitle() : series.getTitle();
                System.out.println("Title: " + title + ", Rating: " + entry.getValue());
            } else {
                // If no movie or series was found for the current rating, print a message
                System.out.println("Entertainment with ID: " + entry.getKey() + " not found.");
            }
        }
    }

    // Function to print all users' ratings along with the titles of the movies or series they rated
    private static void printAllRatingsWithTitles() {
        // Loop through all users in the system
        for (User user : users.values()) {
            System.out.println("Ratings from User: " + user.getFullName());

            // Get all ratings submitted by the current user
            Map<String, Integer> userRatings = user.getRatings();

            // Loop through all ratings submitted by the current user
            for (Map.Entry<String, Integer> entry : userRatings.entrySet()) {
                // Find the movie or series with the ID of the current rating
                Movie movie = findMovieByTitleOrId(entry.getKey());
                Series series = (movie == null) ? findSeriesByTitleOrId(entry.getKey()) : null;

                // If a movie or series was found, print its title and the user's rating for it
                if (movie != null || series != null) {
                    String title = (movie != null) ? movie.getTitle() : series.getTitle();
                    System.out.println("Title: " + title + ", Rating: " + entry.getValue());
                } else {
                    // If no movie or series was found for the current rating, print a message
                    System.out.println("Entertainment with ID: " + entry.getKey() + " not found.");
                }
            }
            System.out.println(); // Print an empty line for readability
        }
    }

    // Function to search a person in the system by their full name
    public static void searchPersonByFullName() {
        // Prompt the user to enter the full name of the person they want to search for
        System.out.print("Please enter the full name to search: ");
        String fullName = getInput();

        // Try to find a person with the given full name
        Person person = persons.get(fullName);

        // If a person was found
        if (person != null) {
            // Print the person's ID and full name
            System.out.println("ID: " + person.getId() + ", Full Name: " + person.getFullName());

            // Check if the person is a director of any movies or series
            boolean foundAsDirector = false;
            List<String> directorShows = new ArrayList<>();
            for (Movie movie : movies) {
                if (movie.getDirector().getFullName().equals(person.getFullName())) {
                    directorShows.add(movie.getTitle());
                    foundAsDirector = true;
                }
            }
            for (Series series : serie) {
                if (series.getDirector().getFullName().equals(person.getFullName())) {
                    directorShows.add(series.getTitle());
                    foundAsDirector = true;
                }
            }
            // If the person is a director, print the titles of the movies and series they directed
            if (foundAsDirector) {
                System.out.println("Shows with " + person.getFullName() + " as Director:");
                directorShows.forEach(System.out::println);
            }

            // Check if the person is an actor in any movies or series
            boolean foundAsActor = false;
            List<String> actorShows = new ArrayList<>();
            for (Movie movie : movies) {
                for (Person actor : movie.getActors()) {
                    if (actor.getFullName().equals(person.getFullName())) {
                        actorShows.add(movie.getTitle());
                        foundAsActor = true;
                        break;
                    }
                }
            }
            for (Series series : serie) {
                for (Person actor : series.getActors()) {
                    if (actor.getFullName().equals(person.getFullName())) {
                        actorShows.add(series.getTitle());
                        foundAsActor = true;
                        break;
                    }
                }
            }
            // If the person is an actor, print the titles of the movies and series they acted in
            if (foundAsActor) {
                System.out.println("Shows with " + person.getFullName() + " as Actor:");
                actorShows.forEach(System.out::println);
            }

            // If the person is neither a director nor an actor, print a message
            if (!foundAsDirector && !foundAsActor) {
                System.out.println("No shows found with " + person.getFullName() + " as Director or Actor.");
            }
        } else {
            // If no person was found with the given full name, print a message
            System.out.println("No person found with full name: " + fullName);
        }
    }

    // Function to print the highest and lowest rated shows a person participated in
    public static void printHighestAndLowestRatedShowsForPerson() {
        System.out.print("Please enter the full name to search: ");

        // Getting user input for full name
        String personFullName = getInput();

        // Retrieving the person with the given name
        Person selectedPerson = persons.get(personFullName);

        // If a person with the given name is found
        if (selectedPerson != null) {
            // List to store shows the person participated in
            List<String> showsPersonParticipated = new ArrayList<>();

            // Check if the person is a director in any movie or series
            for (Movie movie : movies) {
                if (movie.getDirector().getFullName().equals(selectedPerson.getFullName())) {
                    showsPersonParticipated.add(movie.getTitle());
                }
            }
            for (Series series : serie) {
                if (series.getDirector().getFullName().equals(selectedPerson.getFullName())) {
                    showsPersonParticipated.add(series.getTitle());
                }
            }

            // Check if the person is an actor in any movie or series
            for (Movie movie : movies) {
                for (Person actor : movie.getActors()) {
                    if (actor.getFullName().equals(selectedPerson.getFullName())) {
                        showsPersonParticipated.add(movie.getTitle());
                        break;
                    }
                }
            }
            for (Series series : serie) {
                for (Person actor : series.getActors()) {
                    if (actor.getFullName().equals(selectedPerson.getFullName())) {
                        showsPersonParticipated.add(series.getTitle());
                        break;
                    }
                }
            }

            // If the person participated in any show, calculate and display the ratings
            if (!showsPersonParticipated.isEmpty()) {
                displayRatingsOfShows(selectedPerson, showsPersonParticipated);
            } else {
                System.out.println("No shows found with " + selectedPerson.getFullName() + " as Director or Actor.");
            }
        } else {
            System.out.println("No person found with full name: " + personFullName);
        }
    }

    // Function to calculate and display the ratings of the shows a person participated in
    private static void displayRatingsOfShows(Person selectedPerson, List<String> showsPersonParticipated) {
        double highestAverageRating = Double.NEGATIVE_INFINITY;
        String highestRatedShow = "";
        double lowestAverageRating = Double.POSITIVE_INFINITY;
        String lowestRatedShow = "";

        // Iterate over the shows the person participated in and find the highest and lowest rated shows
        for (String show : showsPersonParticipated) {
            Double averageRating = calculateAverageRatingForShow(show);
            if (averageRating != null) {
                if (averageRating > highestAverageRating) {
                    highestAverageRating = averageRating;
                    highestRatedShow = show;
                }
                if (averageRating < lowestAverageRating) {
                    lowestAverageRating = averageRating;
                    lowestRatedShow = show;
                }
            }
        }

        // Display the highest and lowest rated shows
        if (!highestRatedShow.isEmpty() && !lowestRatedShow.isEmpty()) {
            System.out.println("Show with the highest average rating: " + highestRatedShow + " with rating: " + highestAverageRating);
            System.out.println("Show with the lowest average rating: " + lowestRatedShow + " with rating: " + lowestAverageRating);
        } else {
            System.out.println("No ratings found for shows with " + selectedPerson.getFullName() + " as Director or Actor.");
        }
    }

    // Function to calculate the average rating for a show
    public static Double calculateAverageRatingForShow(String showTitle) {
        int totalRating = 0;
        int count = 0;

        // Iterate through all users
        for (User user : users.values()) {
            // Iterate through all the rated shows of the user
            for (String showId : user.getRatings().keySet()) {
                // Check if the showId belongs to the showTitle
                boolean isMovieRatingForShow = findMovieByTitleOrId(showId) != null &&
                        Objects.requireNonNull(findMovieByTitleOrId(showId)).getTitle().equals(showTitle);
                boolean isSeriesRatingForShow = findSeriesByTitleOrId(showId) != null &&
                        Objects.requireNonNull(findSeriesByTitleOrId(showId)).getTitle().equals(showTitle);

                if (isMovieRatingForShow || isSeriesRatingForShow) {
                    // Add the rating to the total and increment the count
                    totalRating += user.getRatingForShow(showId);
                    count++;
                }
            }
        }

        // If there are ratings for the show, calculate the average
        if (count > 0) {
            return (double) totalRating / count;
        }

        // If there are no ratings for the show, return null
        return null;
    }


    // Function to add a favorite person (either actor or director) to a user's favorites
    public static void addFavoritePerson(User user) {
        // Present the user with options
        System.out.println("Who would you like to add as a favorite?");
        System.out.println("1) Actor");
        System.out.println("2) Director");
        System.out.print("Please enter 1 or 2: ");

        // Get the user's choice
        int choice = getValidNumber(1, 2);

        System.out.print("Enter full name: ");
        // Get the full name of the person to be added
        String fullName = getInput();

        // Look up the person in the existing list of persons
        Person person = persons.get(fullName);

        if (person != null) {
            // Add the person as a favorite actor or director based on the user's choice
            if (choice == 1) {
                // Check if the person is already in the favorite actors list
                if (!user.getFavoriteActors().contains(person)) {
                    user.addFavoriteActor(person);
                    System.out.println(fullName + " has been added to your favorite actors list!");
                } else {
                    System.out.println(fullName + " is already in your favorite actors list!");
                }
            } else if (choice == 2) {
                // Check if the person is already in the favorite directors list
                if (!user.getFavoriteDirectors().contains(person)) {
                    user.addFavoriteDirector(person);
                    System.out.println(fullName + " has been added to your favorite directors list!");
                } else {
                    System.out.println(fullName + " is already in your favorite directors list!");
                }
            }
        } else {
            // If the person was not found, notify the user
            System.out.println("No person found with full name: " + fullName);
        }
    }


    // Function to view a user's favorite actors or directors
    private static void viewFavoritePerson(User user) {
        System.out.println("What would you like to view?");
        System.out.println("1) Favorite Actors");
        System.out.println("2) Favorite Directors");
        System.out.print("Please enter 1 or 2: ");
        // Get the user's choice
        int choice = getValidNumber(1, 2);

        // Display the user's favorite actors or directors based on their choice
        if (choice == 1) {
            List<Person> favoriteActors = user.getFavoriteActors();
            if (favoriteActors.isEmpty()) {
                System.out.println("You have no favorite actors.");
            } else {
                System.out.println("Your favorite actors are:");
                for (Person actor : favoriteActors) {
                    System.out.println(actor.getFullName());
                }
            }
        } else if (choice == 2) {
            List<Person> favoriteDirectors = user.getFavoriteDirectors();
            if (favoriteDirectors.isEmpty()) {
                System.out.println("You have no favorite directors.");
            } else {
                System.out.println("Your favorite directors are:");
                for (Person director : favoriteDirectors) {
                    System.out.println(director.getFullName());
                }
            }
        }
    }

    // Function to register famous actors and filmmakers
    private static void registerFamousActors() {
        // Create Person objects for each famous actor/filmmaker
        // The instantiation follows the format: new Person("Full Name", "Birthdate", "Country", "Website")
        Person leonardoDiCaprio = new Person("Leonardo DiCaprio", "11/11/1974", "American", "-");
        Person bradPitt = new Person("Brad Pitt", "18/12/1963", "American", "-");
        Person robertDowneyJr = new Person("Robert Downey Jr.", "4/4/1965", "American", "-");
        Person keanuReeves = new Person("Keanu Reeves", "2/9/1964", "Canadian", "-");
        Person davidFincher = new Person("David Fincher", "28/8/1962", "American", "-");
        Person christopherNolan = new Person("Christopher Nolan", "30/7/1970", "British", "-");
        Person lanaWachowski = new Person("Lana Wachowski", "21/6/1965", "American", "-");
        Person peterJackson = new Person("Peter Jackson", "31/10/1961", "New Zealander", "-");
        Person jossWhedon = new Person("Joss Whedon", "23/6/1964", "American", "-");
        Person davidBenioff = new Person("David Benioff", "25/9/1970", "American", "-");
        Person emiliaClarke = new Person("Emilia Clarke", "23/10/1986", "British", "-");
        Person kitHarington = new Person("Kit Harington", "26/12/1986", "British", "-");
        Person theDufferBrothers = new Person("The Duffer Brothers", "-", "American", "-");
        Person millieBobbyBrown = new Person("Millie Bobby Brown", "19/2/2004", "British", "-");
        Person finnWolfhard = new Person("Finn Wolfhard", "23/12/2002", "Canadian", "-");
        Person gregDaniels = new Person("Greg Daniels", "-", "American", "-");
        Person steveCarell = new Person("Steve Carell", "16/8/1962", "American", "-");
        Person rainnWilson = new Person("Rainn Wilson", "20/1/1966", "American", "-");
        Person markGatiss = new Person("Mark Gatiss", "17/10/1966", "British", "-");
        Person benedictCumberbatch = new Person("Benedict Cumberbatch", "19/7/1976", "British", "-");
        Person martinFreeman = new Person("Martin Freeman", "8/9/1971", "British", "-");
        Person beauWillimon = new Person("Beau Willimon", "-", "American", "-");
        Person kevinSpacey = new Person("Kevin Spacey", "26/7/1959", "American", "-");
        Person robinWright = new Person("Robin Wright", "8/4/1966", "American", "-");
        Person edwardNorton = new Person("Edward Norton", "8/18/1969", "American", "-");
        Person josephGordonLevitt = new Person("Joseph Gordon-Levitt", "17/2/1981", "American", "-");
        Person laurenceFishburne = new Person("Laurence Fishburne", "30/7/1961", "American", "-");
        Person elijahWood = new Person("Elijah Wood", "28/1/1981", "American", "-");
        Person ianMcKellen = new Person("Ian McKellen", "25/5/1939", "English", "-");
        Person chrisEvans = new Person("Chris Evans", "13/6/1981", "American", "-");

        // Each person is then stored in the "persons" hashmap
        // The keys are their full names and the values are the Person objects themselves
        persons.put(edwardNorton.getFullName(), edwardNorton);
        persons.put(chrisEvans.getFullName(), chrisEvans);
        persons.put(ianMcKellen.getFullName(), ianMcKellen);
        persons.put(elijahWood.getFullName(), elijahWood);
        persons.put(josephGordonLevitt.getFullName(), josephGordonLevitt);
        persons.put(laurenceFishburne.getFullName(), laurenceFishburne);
        persons.put(leonardoDiCaprio.getFullName(), leonardoDiCaprio);
        persons.put(bradPitt.getFullName(), bradPitt);
        persons.put(robertDowneyJr.getFullName(), robertDowneyJr);
        persons.put(keanuReeves.getFullName(), keanuReeves);
        persons.put(davidFincher.getFullName(), davidFincher);
        persons.put(christopherNolan.getFullName(), christopherNolan);
        persons.put(lanaWachowski.getFullName(), lanaWachowski);
        persons.put(peterJackson.getFullName(), peterJackson);
        persons.put(jossWhedon.getFullName(), jossWhedon);
        persons.put(davidBenioff.getFullName(), davidBenioff);
        persons.put(emiliaClarke.getFullName(), emiliaClarke);
        persons.put(kitHarington.getFullName(), kitHarington);
        persons.put(theDufferBrothers.getFullName(), theDufferBrothers);
        persons.put(millieBobbyBrown.getFullName(), millieBobbyBrown);
        persons.put(finnWolfhard.getFullName(), finnWolfhard);
        persons.put(gregDaniels.getFullName(), gregDaniels);
        persons.put(steveCarell.getFullName(), steveCarell);
        persons.put(rainnWilson.getFullName(), rainnWilson);
        persons.put(markGatiss.getFullName(), markGatiss);
        persons.put(benedictCumberbatch.getFullName(), benedictCumberbatch);
        persons.put(martinFreeman.getFullName(), martinFreeman);
        persons.put(beauWillimon.getFullName(), beauWillimon);
        persons.put(kevinSpacey.getFullName(), kevinSpacey);
        persons.put(robinWright.getFullName(), robinWright);
    }

    // Function to register famous movies
    private static void registerFamousMovies() {

        // Create Movie objects for each famous movie
        // The instantiation follows the format: new Movie("Title", Year, "Genre", "Country", Director Object, List of Actor Objects)
        // A unique ID is then set for each movie
        // Each movie is then added to the "movies" list
        Movie movie1 = new Movie("Fight Club",1999,"Drama","USA",persons.get("David Fincher"), List.of(persons.get("Brad Pitt"),persons.get("Edward Norton")));
        movie1.setId(1);
        movies.add(movie1);

        Movie movie2 = new Movie("Inception", 2010, "Sci-Fi", "USA", persons.get("Christopher Nolan"), List.of(persons.get("Leonardo DiCaprio"), persons.get("Joseph Gordon-Levitt")));
        movie2.setId(2);
        movies.add(movie2);

        Movie movie3 = new Movie("The Matrix", 1999, "Sci-Fi", "USA", persons.get("Lana Wachowski"), List.of(persons.get("Keanu Reeves"), persons.get("Laurence Fishburne")));
        movie3.setId(3);
        movies.add(movie3);

        Movie movie4 = new Movie("The Lord of the Rings: The Fellowship of the Ring", 2001, "Sci-Fi", "USA", persons.get("Peter Jackson"), List.of(persons.get("Elijah Wood"), persons.get("Ian McKellen")));
        movie4.setId(4);
        movies.add(movie4);


        Movie movie5 = new Movie("The Avengers", 2012, "Sci-Fi", "USA", persons.get("Joss Whedon"), List.of(persons.get("Robert Downey Jr."), persons.get("Chris Evans")));
        movie5.setId(5);
        movies.add(movie5);
    }

    // Function to register famous TV series
    private static void registerFamousSeries() {
        // Create Series objects for each famous TV series
        // The instantiation follows the format: new Series("Title", Start Year, "Genre", "Country", Showrunner Object, List of Actor Objects, Total Seasons, Last Season Episodes, End Year)
        // A unique ID is then set for each series
        // Each series is then added to the "serie" list
        Series gameOfThrones = new Series("Game of Thrones",
                2011, "Drama, Sci-Fi",
                "United States", persons.get("David Benioff"), List.of(persons.get("Emilia Clarke"), persons.get("Kit Harington")),
                8, 10, 2019);
        gameOfThrones.setId(6);
        Series strangerThings = new Series("Stranger Things", 2016, "Sci-Fi, Horror, Thriller",
                "United States", persons.get("The Duffer Brothers"), List.of(persons.get("Millie Bobby Brown"), persons.get("Finn Wolfhard")),
                5, 8, 2022);
        strangerThings.setId(7);
        Series theOffice = new Series("The Office", 2005, "Comedy", "United States",
                persons.get("Greg Daniels"), List.of(persons.get("Steve Carell"), persons.get("Rainn Wilson")), 9, 26, 2013);
        theOffice.setId(8);
        Series sherlock = new Series("Sherlock", 2010, "Crime, Drama, Thriller", "United Kingdom",
                persons.get("Mark Gatiss"), List.of(persons.get("Benedict Cumberbatch"), persons.get("Martin Freeman")),
                4, 3, 2017);
        sherlock.setId(9);
        Series houseOfCards = new Series("House of Cards", 2013, "Drama", "United States",
                persons.get("Beau Willimon"), List.of(persons.get("Kevin Spacey"), persons.get("Robin Wright")), 6, 13, 2018);
        houseOfCards.setId(10);

        serie.add(gameOfThrones);
        serie.add(strangerThings);
        serie.add(theOffice);
        serie.add(sherlock);
        serie.add(houseOfCards);
    }
}