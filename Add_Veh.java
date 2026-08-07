import java.util.ArrayList;

public class Add_Veh {
    private ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();
    public void addCar(String plateNum, String model, double baseRate, boolean available, int seats) {
        vehicles.add(new Car(plateNum, model, baseRate, available, seats));
    }

    public void addMotorcycle(String plateNum, String model, double baseRate, boolean available, int cc) {
        vehicles.add(new Motorcycle(plateNum, model, baseRate, available, cc));
    }

    public void addVan(String plateNum, String model, double baseRate, boolean available, int cargoCapacity) {
        vehicles.add(new Van(plateNum, model, baseRate, available, cargoCapacity));
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    // Convenience list, used for plate-number duplicate checks and lookups
    public ArrayList<String> getPlateNumbers() {
        ArrayList<String> plates = new ArrayList<String>();
        for (Vehicle v : vehicles) {
            plates.add(v.getPlateNum());
        }
        return plates;
    }
}