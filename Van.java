public class Van extends Vehicle {
    private double cargoCapacity;

    public Van(String plateNum, String model, double baseRate, boolean available, double cargoCapacity) {
        super("Van", plateNum, model, baseRate, available);
        this.cargoCapacity = cargoCapacity;
    }

    public double getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public String getExtraInfo() {
        return String.format("%.0f kg Cargo", cargoCapacity);
    }
}