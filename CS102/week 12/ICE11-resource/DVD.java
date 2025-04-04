
public class DVD {
    private String title;
    private String genre;
    private double price;
    private int year;

    public DVD(String title, int year, String genre, double price) {
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public String toString() {
        return "[title=" + title + ", genre=" + genre + ", price=" + price + ", year=" + year + "]";
    }
}
