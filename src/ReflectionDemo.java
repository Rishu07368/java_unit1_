import java.lang.reflect.*;

public class ReflectionDemo {
    public static void main(String[] args) throws ClassNotFoundException {
        Class<?> c = Class.forName("java.lang.String");
        System.out.println("Class name: " + c.getName());
        Method[] methods = c.getDeclaredMethods();
        System.out.println("Number of methods: " + methods.length);
        for (int i = 0; i < Math.min(5, methods.length); i++) {
            System.out.println("  - " + methods[i].getName());
        }
    }
}
