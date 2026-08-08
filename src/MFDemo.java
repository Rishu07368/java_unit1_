interface Printer {
    void print(String doc);
    default void greet() { System.out.println("Printer ready"); }
}

interface Scanner {
    void scan(String doc);
}

class MultiFunctionDevice implements Printer, Scanner {
    public void print(String doc) { System.out.println("Printing: " + doc); }
    public void scan(String doc) { System.out.println("Scanning: " + doc); }
}

public class MFDemo {
    public static void main(String[] args) {
        MultiFunctionDevice mfd = new MultiFunctionDevice();
        mfd.greet();
        mfd.print("report.pdf");
        mfd.scan("photo.jpg");
    }
}
