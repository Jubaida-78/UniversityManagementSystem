package University;

public class SecurityGuard {
    private String name;

    public SecurityGuard(String name) {
        this.name = name;
    }

    public void checkID(String personName) {
        System.out.println("Security Guard " + name + " is checking ID of " + personName);
    }
}