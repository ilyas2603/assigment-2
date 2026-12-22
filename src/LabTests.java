public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        Song song = new Song("Morning", artist, 185);
        Playlist playlist = new Playlist("Mix", 2);

        // Normal cases
        check("Artist name", artist.getName().equals("Aru Nova"));
        check("Artist active after debut", artist.isActiveIn(2020));
        check("Song duration", song.duration().equals("3:05"));
        check("Add song", playlist.add(song));
        song.play();
        check("Like after play", song.like());
        check("Like rate", song.likeRate() == 1.0);

        // Boundary cases
        check("Debut year 1900", new Artist("A", "pop", 1900).getDebutYear() == 1900);
        check("Debut year 2026", new Artist("A", "pop", 2026).getDebutYear() == 2026);
        check("Length 1 second", new Song("A", artist, 1).getSeconds() == 1);
        check("Length 3600 seconds", new Song("A", artist, 3600).getSeconds() == 3600);
        check("Capacity minimum", new Playlist("A", 0).getCapacity() == 1);
        check("Capacity maximum", new Playlist("A", 101).getCapacity() == 100);
        check("Move first song rejected", !playlist.moveUp(0));

        // Invalid cases
        Artist unknown = new Artist(null, " ", 1899);
        check("Unknown artist", unknown.getName().equals("Unknown artist")
                && unknown.getGenre().equals("other") && unknown.getDebutYear() == 0);
        check("Unknown artist inactive", !unknown.isActiveIn(2026));
        Song invalid = new Song(null, null, -1);
        check("Invalid song", invalid.getTitle().equals("Untitled")
                && invalid.getArtist() != null && invalid.getSeconds() == 0);
        check("Unknown duration", invalid.duration().equals("-:--"));
        check("No like without play", !invalid.like());
        check("Duplicate rejected", !playlist.add(song));
        check("Null rejected", !playlist.add(null));
        check("Invalid index", playlist.get(-1) == null && playlist.remove(9) == null);

        // Defensive copy
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", playlist.get(0) == song);

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
