class Animal {
    void sound() { System.out.println("some sound"); }
}
class Cat extends Animal {
    void sound() { System.out.println("meow"); }
}
class Dog extends Animal {
    void sound() { System.out.println("bark"); }
}

public class PolyDemo2 {
    public static void main(String[] args) {
        Animal a;
        a = new Cat();
        a.sound();
        a = new Dog();
        a.sound();
    }
}
