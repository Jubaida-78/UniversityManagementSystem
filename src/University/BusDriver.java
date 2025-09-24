package University;

public class BusDriver {
    private String name;
    private String busNo;

    public BusDriver(String name, String busNo) {
        this.name = name;
        this.busNo = busNo;
    }

    public void drive() {
        System.out.println("Driver " + name + " is driving " + busNo);
    }
}