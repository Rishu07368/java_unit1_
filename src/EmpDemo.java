abstract class Employee {
    String name;
    Employee(String name) { this.name = name; }
    void showName() { System.out.println("Employee: " + name); }
    abstract double calculateSalary();
}

class Manager extends Employee {
    double base, bonus;
    Manager(String name, double base, double bonus) {
        super(name);
        this.base = base;
        this.bonus = bonus;
    }
    @Override
    double calculateSalary() { return base + bonus; }
}

class Developer extends Employee {
    double hours, rate;
    Developer(String name, double hours, double rate) {
        super(name);
        this.hours = hours;
        this.rate = rate;
    }
    @Override
    double calculateSalary() { return hours * rate; }
}

public class EmpDemo {
    public static void main(String[] args) {
        Employee[] staff = {
            new Manager("Rahul", 50000, 10000),
            new Developer("Priya", 160, 500)
        };
        for (Employee e : staff) {
            e.showName();
            System.out.println("  Salary: " + e.calculateSalary());
        }
    }
}
