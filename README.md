# Assignment 2 — Playlist

## 1. What program does

This Java program organizes songs into playlists. Each `Song` has an `Artist` and keeps track of its plays and likes. A `Playlist` stores songs in an array to keep them in order. When two playlists share a song, playing it from either playlist increases the same play count.

## 2. Compile and run

Open a terminal in the project folder that contains `src`. Use JDK 17 or later.

**Compile the Java files**

```sh
javac -d out src/*.java
```

**Run the program**

```sh
java -cp out Main
```

**Run all tests**

```sh
java -cp out LabTests
```
### Screenshots

**Main output**

<img width="1226" height="440" alt="main" src="https://github.com/user-attachments/assets/1f4f21f5-17d8-417a-813f-ce20ad20f313" />

**All tests passing**

<img width="1214" height="380" alt="image" src="https://github.com/user-attachments/assets/0fa6e782-5c60-4800-bd39-4756f60afd0e" />

uml diagram

<img width="2380" height="600" alt="umldiagram" src="https://github.com/user-attachments/assets/f6ceae23-7b5f-4bee-b96f-c6fbbef0d0ee" />

## 3. Design and debugging

### Why can getArtist() return the original object?

An `Artist` is immutable. Its fields are `final`, and it has no setters. Even if I have a reference to the original artist, I cannot change its details.

### Why does getSongs() return a new array?

If I got the playlist’s own array, I could write `songs[0] = null` and erase the first entry without calling a playlist method. With a copy, that change affects only my array. Both arrays still refer to the same songs, so their play counts and likes stay in sync.

### Why is the link between Playlist and Song an aggregation?

A song can exist before I add it to a playlist. If I remove it from one playlist, I can still play it from another. The playlist groups songs together without controlling how long they exist.

### One problem I fixed

When I opened the project in IntelliJ IDEA, the Modules list was empty. I imported `assignment2.iml` through **Project Structure → Modules → Import Module**. The module then appeared in the list, and IntelliJ recognized `src` as its source folder.

## 4. AI use

I used ChatGPT to help write the test cases and the `check` helper method in `LabTests.java`. I also used it to revise this README, create the UML diagram and troubleshoot the IntelliJ IDEA project settings.
