public class OperatorDemo {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println("a + b = " + (a + b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        System.out.println("a > b: " + (a > b));
        int x = 0;
        System.out.println(x != 0 && 10/x > 1);
        int max = (a > b) ? a : b;
        System.out.println("max = " + max);
        double d = 9.78;
        int i = (int) d;
        System.out.println("casted = " + i);
    }
}
