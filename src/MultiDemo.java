class Person {
    String name;
    Person(String name) {
        this.name = name;
        System.out.println("Person constructor");
    }
}

class Employee extends Person {
    double salary;
    Employee(String name, double salary) {
        super(name);
        this.salary = salary;
        System.out.println("Employee constructor");
    }
}

class Manager extends Employee {
    String dept;
    Manager(String name, double salary, String dept) {
        super(name, salary);
        this.dept = dept;
        System.out.println("Manager constructor");
    }
}

public class MultiDemo {
    public static void main(String[] args) {
        Manager m = new Manager("Rahul", 50000, "Sales");
        System.out.println(m.name + ", " + m.salary + ", " + m.dept);
    }
}
