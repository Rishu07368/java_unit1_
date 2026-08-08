public class MethodDemo {
    static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }
    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }
    public static void main(String[] args) {
        int result = add(5, 7);
        System.out.println("Sum = " + result);
        greet("Rahul");
    }
}
