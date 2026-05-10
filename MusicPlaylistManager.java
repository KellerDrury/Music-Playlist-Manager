import java.util.*;

/**
 * Main program for the Music Playlist Manager.
 */
public class MusicPlaylistManager {

    // List
    private static ArrayList<Song> playlist = new ArrayList<>();

    // Map -> Artist -> Album -> List of Songs
    private static HashMap<String, HashMap<String, ArrayList<Song>>> songMap = new HashMap<>();

    // Queue
    private static Queue<Song> playQueue = new LinkedList<>();

    // Stack
    private static Stack<Song> removedSongs = new Stack<>();

    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Music Playlist Manager =====");
            System.out.println("1. Add Song");
            System.out.println("2. Display Songs");
            System.out.println("3. Remove Song");
            System.out.println("4. Undo Remove");
            System.out.println("5. Sort Songs By Title");
            System.out.println("6. Add Songs To Play Queue");
            System.out.println("7. Play Next Song");
            System.out.println("8. Display Artist And Album Map");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addSong();
                    break;
                case 2:
                    displaySongs();
                    break;
                case 3:
                    removeSong();
                    break;
                case 4:
                    undoRemove();
                    break;
                case 5:
                    sortSongs();
                    break;
                case 6:
                    addSongsToQueue();
                    break;
                case 7:
                    playNextSong();
                    break;
                case 8:
                    displayMap();
                    break;
                case 9:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 9);
    }

    /**
     * Adds a song to playlist and map.
     */
    public static void addSong() {

        System.out.print("Enter song title: ");
        String title = input.nextLine();

        System.out.print("Enter artist: ");
        String artist = input.nextLine();

        System.out.print("Enter album: ");
        String album = input.nextLine();

        Song song = new Song(title, artist, album);

        playlist.add(song);

        for (int i = 0; i < playlist.size() - 1; i++) {

            for (int j = 0; j < playlist.size() - i - 1; j++) {

                if (playlist.get(j).compareTo(playlist.get(j + 1)) > 0) {

                    Song temp = playlist.get(j);
                    playlist.set(j, playlist.get(j + 1));
                    playlist.set(j + 1, temp);
                }
            }
        }

        System.out.println("Songs sorted by title.");
    }

    /**
     * Adds all songs to queue.
     */
    public static void addSongsToQueue() {

        playQueue.clear();

        for (Song song : playlist) {
            playQueue.add(song);
        }

        System.out.println("Songs added to play queue.");
    }

    /**
     * Plays next song from queue.
     */
    public static void playNextSong() {

        if (playQueue.isEmpty()) {
            System.out.println("No songs in queue.");
            return;
        }

        Song currentSong = playQueue.poll();

        System.out.println("Now Playing: " + currentSong);
    }

    /**
     * Displays artist and album map.
     */
    public static void displayMap() {

        if (songMap.isEmpty()) {
            System.out.println("No songs in map.");
            return;
        }

        System.out.println("\nArtist -> Album -> Songs\n");

        for (String artist : songMap.keySet()) {

            System.out.println("Artist: " + artist);

            HashMap<String, ArrayList<Song>> albumMap = songMap.get(artist);

            for (String album : albumMap.keySet()) {

                System.out.println("  Album: " + album);

                ArrayList<Song> songs = albumMap.get(album);

                for (Song song : songs) {
                    System.out.println("    - " + song.getTitle());
                }
            }
        }
    }
}
