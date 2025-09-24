package University;

public class AdminStaff {
    private String name;

    public AdminStaff(String name) {
        this.name = name;
    }

    public void manageDocs() {
        System.out.println(name + " is managing university documents.");
    }
}