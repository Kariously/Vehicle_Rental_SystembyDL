public class Car extends Vehicle {
    private int seats;

    public Car(String plateNum, String model, double baseRate, boolean available, int seats) {
        super("Car", plateNum, model, baseRate, available);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    @Override
    public String getExtraInfo() {
        return seats + " Seats";
    }
}