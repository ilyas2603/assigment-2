public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    public Song(String title, Artist artist, int seconds)
    {
        if (title == null || title.isBlank())
            this.title = "Untitled";
        else
            this.title = title;

        if (artist == null)
            this.artist = new Artist(null, null, 0);
        else
            this.artist = artist;

        if (seconds < 1 || seconds > 3600)
            this.seconds = 0;
        else
            this.seconds = seconds;

        this.plays = 0;
        this.likes = 0;
    }

    public void play()
    {
        plays++;
    }

    public boolean like()
    {
        if (likes == plays)
            return false;

        likes++;
        return true;
    }

    public double likeRate()
    {
        if (plays == 0)
            return 0.0;
        return (double)likes / plays;
    }

    public String duration()
    {
        if (getSeconds() == 0)
            return "-:--";
        int minutes = (getSeconds() / 60);
        int secs = (getSeconds() % 60);
        return String.format("%d:%02d", minutes, secs);
    }

    @Override
    public String toString()
    {
        return getTitle() + " " + getArtist().getName() + " " + duration() + " " + getPlays() + " " + getLikes();
    }

    String getTitle()
    {
        return title;
    }
    Artist getArtist()
    {
        return artist;
    }
    int getSeconds()
    {
        return seconds;
    }
    int getPlays()
    {
        return plays;
    }
    int getLikes()
    {
        return likes;
    }
}
