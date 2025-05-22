import java.io.*;

public class BufferedReaderExample {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("board.txt"));
            String line;

            // readLine()
            while ((line = br.readLine()) != null) {
                System.out.println("Read line: " + line);
            }

            br.close();

            // read()
            BufferedReader br2 = new BufferedReader(new FileReader("board.txt"));
            int character;
            System.out.print("Characters read: ");
            while ((character = br2.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
            br2.close();

            // ready()
            BufferedReader br3 = new BufferedReader(new FileReader("board.txt"));
            System.out.println("BufferedReader ready: " + br3.ready());
            br3.close();

            // skip()
            BufferedReader br4 = new BufferedReader(new FileReader("board.txt"));
            br4.skip(5); // Skip first 5 characters
            System.out.println("After skip, first character: " + (char) br4.read());
            br4.close();

            // mark() and reset()
            BufferedReader br5 = new BufferedReader(new FileReader("board.txt"));
            br5.mark(100);
            System.out.println("First character: " + (char) br5.read());
            br5.reset();
            System.out.println("After reset, first character again: " + (char) br5.read());
            br5.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
