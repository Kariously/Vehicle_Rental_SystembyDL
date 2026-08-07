public abstract class Vehicle {
    private String type;
    private String plateNum;
    private String model;
    private double baseRate;
    private boolean available;

    public Vehicle(String type, String plateNum, String model, double baseRate, boolean available) {
        this.type = type;
        this.plateNum = plateNum;
        this.model = model;
        this.baseRate = baseRate;
        this.available = available;
    }

    public String getType() {
        return type;
    }

    public String getPlateNum() {
        return plateNum;
    }

    public String getModel() {
        return model;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getExtraInfo();
}