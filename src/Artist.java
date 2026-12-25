public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear)
    {
        if(name == null || name.isBlank()) {
            this.name = "Unknown artist"; }
        else {
            this.name = name; }

        if (genre == null || genre.isBlank()) {
            this.genre = "other"; }
        else{
            this.genre = genre; }

        if( debutYear < 1900 || debutYear > 2026) {
            this.debutYear = 0; }
        else {
            this.debutYear = debutYear;
        }
    }

    public boolean isActiveIn(int year)
    {
        if (year >= getDebutYear() && getDebutYear() !=0)
            { return true; }
        return false;
    }

    @Override
    public String toString() {
        return (getDebutYear() == 0)  ? (getName() + " (" + getGenre() + ", with an unknown year)")
                : (getName() + " (" + getGenre() + ", since " + getDebutYear() + ")");
    }

    String getName()
    {
        return name;
    }
    String getGenre()
    {
        return genre;
    }
    int getDebutYear()
    {
        return debutYear;
    }
}
