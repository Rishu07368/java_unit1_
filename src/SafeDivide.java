public class SafeDivide {
    static int safeDivide(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("  Error: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("  finally: divide attempted");
        }
    }

    public static void main(String[] args) {
        System.out.println("Case 1: 10/2");
        System.out.println("Result: " + safeDivide(10, 2));

        System.out.println("Case 2: 10/0");
        System.out.println("Result: " + safeDivide(10, 0));
    }
}
