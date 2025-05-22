public class Player implements Comparable<Player> {
    private String name;
    private String title;
    private int wins;

    public Player(String name, String title, int wins) {
        this.name = name;
        this.title = title;
        this.wins = wins;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public int getWins() {
        return wins;
    }

    public int compareTo(Player otherPlayer) {
        return name.compareTo(otherPlayer.name);
    }

    @Override
    public String toString() {
        return "[" + name + "," + title + "," + wins + "]";
    }
}