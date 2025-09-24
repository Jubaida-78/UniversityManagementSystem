package University;

public class VC extends Person {
    private String password;

    public VC(String name, String password) {
        super(name, 55);
        this.password = password;
    }

    public void accessPortal() {
        if (password.equals("admin123")) {
            System.out.println("VC " + name + " accessed admin portal.");
        } else {
            System.out.println("Access denied for VC " + name);
        }
    }

    @Override
    public void introduce() {
        System.out.println("I am Vice Chancellor " + name);
    }
}