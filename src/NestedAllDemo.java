class Outer1 {
    static int x = 10;
    static class Nested {
        void show() { System.out.println("x = " + x); }
    }
}

class Outer2 {
    private int data = 99;
    class Inner {
        void display() { System.out.println("data = " + data); }
    }
    void createInner() {
        Inner i = new Inner();
        i.display();
    }
}

interface Greeting {
    void sayHello();
}

public class NestedAllDemo {
    public static void main(String[] args) {
        Outer1.Nested n = new Outer1.Nested();
        n.show();

        Outer2 o = new Outer2();
        o.createInner();
        Outer2.Inner i = o.new Inner();
        i.display();

        Greeting g = new Greeting() {
            public void sayHello() { System.out.println("Hello from anon!"); }
        };
        g.sayHello();
    }
}
