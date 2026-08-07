public class Van extends Vehicle {
    private int cargoCapacity;

    public Van(String plateNum, String model, double baseRate, boolean available, int cargoCapacity) {
        super("Van", plateNum, model, baseRate, available);
        this.cargoCapacity = cargoCapacity;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public String getExtraInfo() {
        return cargoCapacity + " kg Cargo";
    }
}