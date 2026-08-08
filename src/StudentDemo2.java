class Student {
    String name;
    int roll;
    double marks;
    static String college = "XYZ University";

    void display() {
        System.out.println(name + " | " + roll + " | " + marks + " | " + college);
    }

    static void changeCollege(String newName) {
        college = newName;
    }
}

public class StudentDemo2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Rahul"; s1.roll = 101; s1.marks = 85.5;
        Student s2 = new Student();
        s2.name = "Priya"; s2.roll = 102; s2.marks = 92.0;
        s1.display();
        s2.display();
        Student.changeCollege("ABC Institute");
        s1.display();
    }
}
