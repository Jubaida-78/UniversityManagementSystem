package University;

public class Founder extends Person {

    public Founder(String name, int age) {
        super(name, age);
    }

    public void launchCeremony() {
        System.out.println(name + " (Founder) is launching the new semester ceremony.");
    }

    @Override
    public void introduce() {
        System.out.println("I am Founder " + name);
    }
}