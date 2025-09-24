package University;

public class Treasurer {
    private String name;
    private double budget;
    static {
        System.out.println("Static Block: Treasurer class loaded");
    }

    public Treasurer(String name, double budget) {
        this.name = name;
        this.budget = budget;
    }

    public void allocateBudget() {
        System.out.println(name + " allocated budget: " + Math.round(budget));
    }
}