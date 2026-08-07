public class Motorcycle extends Vehicle {
    private int cc;

    public Motorcycle(String plateNum, String model, double baseRate, boolean available, int cc) {
        super("Motorcycle", plateNum, model, baseRate, available);
        this.cc = cc;
    }

    public int getCc() {
        return cc;
    }

    @Override
    public String getExtraInfo() {
        return cc + " CC";
    }
}