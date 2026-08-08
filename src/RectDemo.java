class Rectangle {
    double length, width;
    static int count = 0;

    Rectangle() { count++; }

    double area() { return length * width; }
    double perimeter() { return 2 * (length + width); }
}

public class RectDemo {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.length = 5; r1.width = 3;
        Rectangle r2 = new Rectangle();
        r2.length = 4; r2.width = 6;
        System.out.println("r1 area: " + r1.area() + ", perimeter: " + r1.perimeter());
        System.out.println("r2 area: " + r2.area() + ", perimeter: " + r2.perimeter());
        System.out.println("Total rectangles: " + Rectangle.count);
    }
}
