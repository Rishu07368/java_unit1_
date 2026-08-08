import java.io.*;

public class ThrowsDemo {
    static void readFile() throws IOException {
        FileReader f = new FileReader("nonexistent.txt");
        f.read();
        f.close();
    }

    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
