package University;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to University Management System");

        // Scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String sname = scanner.nextLine();

        Student student = new Student(sname, 20, 3.8);
        student.display();

        Teacher teacher = new Teacher("Dr. Rafiq", "Physics");
        teacher.teach();

        VC vc = new VC("Dr. Nasim", "admin123");
        vc.accessPortal();

        Founder founder = new Founder("Sir Ali", 70);
        founder.launchCeremony();

        Treasurer treasurer = new Treasurer("Mr. Mahmud", 500000);
        treasurer.allocateBudget();

        Registrar registrar = new Registrar();
        registrar.registerStudent(student);

        AdminStaff admin = new AdminStaff("Ms. Ruma");
        admin.manageDocs();

        SecurityGuard guard = new SecurityGuard("Jamal");
        guard.checkID(student.name);

        BusDriver driver = new BusDriver("Salam", "Bus-5");
        driver.drive();

        // Math & static block usage
        System.out.println("Student CGPA squared: " + Math.pow(student.cgpa, 2));

        // Polymorphism, Upcasting and Downcasting
        Person p = new Teacher("Dr. Karim", "Math");
        p.introduce();
        if (p instanceof Teacher) {
            Teacher t = (Teacher) p;
            t.teach();
        }

        // Thread
        MyThread thread = new MyThread();
        thread.start();

        // Exception handling
        try {
            int result = 100 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // Finalize and garbage collection
        student = null;
        System.gc();
    }
}