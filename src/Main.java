public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Fakemink", "cloudRap", 2018);
        Artist a2 = new Artist("Lana del ray", "hip-hop", 2021);
        Artist invalidArtist = new Artist(null, null, 1800);

        Song s1 = new Song("Night, blooming jasmine", a1, 96);
        Song s2 = new Song("Ultraviolence", a2, 124);
        Song s3 = new Song("Young and beautiful", 298);
        Song s4 = new Song("Ilyas", a2, 195);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist p1 = new Playlist("First playlist", 5);
        Playlist p2 = new Playlist("Second playlist", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();
        s1.like();
        s2.like();

        System.out.println("\nShared song plays in first playlist: " + p1.get(0).getPlays());
        System.out.println("Shared song plays in second playlist: " + p2.get(0).getPlays());
        System.out.println("Same object: " + (p1.get(0) == p2.get(0)));

        p1.moveUp(1);
        Song removed = p1.remove(2);
        System.out.println("Removed: " + removed);
        System.out.println("Most played: " + p1.mostPlayed());

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("Original playlist unchanged: " + (p1.get(0) != null));

        System.out.println("\nPlaylist reports:");
        System.out.println(p1);
        System.out.println(p2);
    }
}
