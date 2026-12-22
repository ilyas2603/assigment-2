# Assignment 2 — Playlist

## 1. Program and diagram

This Java project uses three classes to model a music playlist. An `Artist` stores details that stay the same once the object is created. A `Song` keeps track of how many times it has been played and liked. A `Playlist` uses an array to keep songs in order.

Two playlists can share the same `Song` object. For example, if you play a song from one playlist, you’ll see the updated play count in both.

![UML class diagram](docs/classes.png)

## 2. Compile and run

Use JDK 17 or later. Open a terminal in the project’s root folder and run these commands in order.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

The first command compiles the Java files into the `out` folder. The second runs the main program, and the third runs the tests.

### Screenshots

1. [Main program output](docs/screenshots/main.png)
2. [LabTests results](docs/screenshots/labtest)
3. [UML class diagram](docs/classes.png)

## 3. Design and debugging

### Why the getters work differently

`getArtist()` returns the original `Artist` object. Its fields are `final`, and the class has no setters, so callers cannot change the artist’s details.

`getSongs()` returns a copy of the array. Each entry still points to the same `Song` object, but callers can rearrange the copy without changing the order of songs in the playlist.

### Why the diagram shows aggregation

A song can exist on its own and appear in several playlists. Removing it from one playlist leaves it available in the others. This relationship is called **aggregation**.

### Debugging example

If `getSongs()` returns the playlist’s internal array, a caller can set `songs[0] = null` on the returned array and clear the first entry in the playlist. Returning a copy fixes the problem because the assignment changes only the copy.

## 4. AI use

I used ChatGPT to help write this README and the `LabTests` class, including the test cases and the `check` helper method. I also used it to draft the UML class diagram.
