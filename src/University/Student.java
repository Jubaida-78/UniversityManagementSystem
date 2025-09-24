package University;

public class Student {
    public String name;
    int age;
    public double cgpa;
    static String universityName = "Leading University";

    public Student(String name, int age, double cgpa){
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
    }

    public void display(){
        System.out.println("Student: " + name + ", Age: " + age + ", CGPA: " + cgpa);
    }

    @Override
    protected void finalize(){
        System.out.println("Student object finalized (garbage collected).");
    }
}