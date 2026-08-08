class Circle {
    double radius;

    Circle() {
        this(1);
    }

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }
}

public class CircleDemo {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        Circle c2 = new Circle(5);
        System.out.println("c1 radius=" + c1.radius + ", area=" + c1.area());
        System.out.println("c2 radius=" + c2.radius + ", area=" + c2.area());
    }
}
