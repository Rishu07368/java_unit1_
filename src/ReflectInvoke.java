import java.lang.reflect.*;

class Person {
    private String name = "Rahul";

    public void sayHello() {
        System.out.println("Hello from " + name);
    }
}

public class ReflectInvoke {
    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName("Person");
        Object obj = c.getDeclaredConstructor().newInstance();

        Field f = c.getDeclaredField("name");
        f.setAccessible(true);
        Object value = f.get(obj);
        System.out.println("name = " + value);

        Method m = c.getDeclaredMethod("sayHello");
        m.invoke(obj);
    }
}
