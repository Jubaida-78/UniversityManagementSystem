package University;

public class Teacher extends Person {
    private String subject;

    public Teacher(String name, String subject) {
        super(name, 40);
        this.subject = subject;
    }

    public void teach() {
        System.out.println(name + " is teaching " + subject);
    }

    @Override
    public void introduce() {
        System.out.println("Hello, I’m Prof. " + name + ", subject: " + subject);
    }
}