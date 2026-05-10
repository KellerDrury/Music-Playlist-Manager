/**
 * Song class used to store information about a song.
 * Implements Comparable so songs can be sorted by title.
 */
public class Song implements Comparable<Song> {

    private String title;
    private String artist;
    private String album;

    /**
     * Constructor for Song object.
     *
     * @param title song title
     * @param artist song artist
     * @param album song album
     */
    public Song(String title, String artist, String album) {
        this.title = title;
        this.artist = artist;
        this.album = album;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    /**
     * Compares songs by title.
     */
    @Override
    public int compareTo(Song other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public String toString() {
        return "Title: " + title + " | Artist: " + artist + " | Album: " + album;
    }
}