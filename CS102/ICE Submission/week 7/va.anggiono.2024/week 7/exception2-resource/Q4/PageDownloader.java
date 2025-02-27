import java.net.URL;
import java.io.IOException;
import java.util.Scanner;

public class PageDownloader {
    public static void main(String[] args) {
        // boolean isRunning = true;
        // while (isRunning) {
        try {
        Scanner console = new Scanner(System.in);

        System.out.print("Enter the URL> ");
        String websiteURL = console.nextLine();

        URL url = new URL(websiteURL);

        Scanner sc = new Scanner(url.openStream());

        while (sc.hasNext()) {
            System.out.println(sc.nextLine());
        }
        // isRunning = false;
    } catch (IOException e) {
        System.out.println("Invalid URL");
    }
}
}
