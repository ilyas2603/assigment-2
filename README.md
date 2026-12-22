# Assignment 2 — Playlist

## 1. Program and diagram
This Java program models artists, songs and playlists. An artist is immutable, while a song tracks its plays and likes. A playlist stores songs in order using an array. The same song can be shared by multiple playlists.
[](docs/classes.png)

## 2. Compile and run
Use Java 17 or newer. From the project root:

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Screenshots
1) Main
[Main](docs/screenshots/main.png) 
2.LLabtest
[Labtest](docs/screenshots/labtest)
3.DDiagram
[Diagram](docs/classes.png)

## 3. Design and debugging
`getArtist()` can return the artist object because its fields are final and it has no setters. The caller cannot change the artist's state through its public methods. `getSongs()` must return a new array because arrays are mutable. Returning the internal array would allow the caller to replace or remove entries without using the playlist methods.

The Playlist–Song relationship is aggregation because a song exists independently of a playlist and can belong to several playlists.

Bug and fix (example to adapt to your actual experience): Returning the internal song array allowed external code to change the playlist. I fixed this by returning a new array containing the same song references.

## 4. AI use
I used ChatGPT to help write this README and the LabTests class, including the test cases and the check helper. ChatGPT also helped draft the UML diagram.
