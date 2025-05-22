import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class WriteToFile {

    public static void main(String[] args) {

        // 1. Writing to a file (overwrites existing content)
        writeFile("output_replace.txt", "This text will replace the file content.");

        // 2. Appending text to a file
        appendToFile("output_append.txt", "This text will be appended.");

        // 3. Writing multiple lines to a file
        List<String> lines = Arrays.asList("First line", "Second line", "Third line");
        writeMultipleLines("output_lines.txt", lines);

        // 4. Writing with manual flush
        writeWithFlush("output_flush.txt", "This content is flushed manually.");

        // 5. Writing with custom encoding (UTF-8)
        writeWithEncoding("output_utf8.txt", "Writing with UTF-8 encoding: こんにちは世界");
    }

    /**
     * 1. Write (replace) content in a file.
     */
    public static void writeFile(String filename, String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write(content);
            // No need to call flush() or close(), handled automatically
            System.out.println("File written (replaced): " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 2. Append content to a file.
     */
    public static void appendToFile(String filename, String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true))) {
            bw.write(content);
            bw.newLine(); // Adds a line separator after the text
            System.out.println("Content appended to: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 3. Write multiple lines to a file.
     */
    public static void writeMultipleLines(String filename, List<String> lines) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine(); // Add new line after each string
            }
            System.out.println("Multiple lines written to: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 4. Write to a file and manually flush the buffer.
     */
    public static void writeWithFlush(String filename, String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write(content);
            bw.flush(); // Forces writing to the file immediately
            System.out.println("File written with manual flush: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 5. Write to a file with UTF-8 encoding.
     */
    public static void writeWithEncoding(String filename, String content) {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(filename), StandardCharsets.UTF_8))) {
            bw.write(content);
            System.out.println("File written with UTF-8 encoding: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
