# Java Entertainment App

A console app for movies and series. You can register shows, search them, rate them and keep a list of favourite actors and directors. I wrote it in Java for a course at Harokopio University of Athens.

## What it does

- Register movies, series and mini series, with their director and actors
- Update the seasons, episodes and actors of a series
- Search shows by title or by year
- Create a user, log in and rate shows from 1 to 10
- See the highest and the lowest rated show of an actor or director
- Keep favourite actors and directors

It starts with 5 movies, 5 series and 30 people, so there is something to try.

Everything stays in memory. When you close the app, new shows, users and ratings are gone. Passwords are also kept as plain text in memory, so do not use a real one.

## Run it

You need Java 15 or newer and Maven.

```bash
mvn package
java -jar target/entertainment-app.jar
```

## Classes

| Class | What it is |
|---|---|
| `EntertainmentApp` | The menus and all the actions |
| `Movie` | A movie |
| `Series` | A series, extends `Movie` |
| `Person` | An actor or director |
| `User` | A user with ratings and favourites |

## Changes since the coursework version

- IDs were random, so two shows could get the same one. Every show and person now gets the next free number.
- Two shows with the same title shared one average rating. Ratings now belong to one show.
- Typing text as the year of the last season crashed the app.
- The last season cannot be before the first release.
- You can log in and search for people without matching capital letters exactly.
- The app closes normally if the input ends early.
- The project and package names were changed to describe the app.

Tested by hand on Linux with Java 17. There are no automated tests.

## Author

Alex Aratos
