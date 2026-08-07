import java.util.ArrayList;

public class Add_Veh {
    private ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();

    // Data reaching this class is already validated in Veh_Ren_Sys before
    // being passed in, so this class's only job is to build the right
    // subclass and store it.

    public void addCar(String plateNum, String model, double baseRate, boolean available, int seats) {
        vehicles.add(new Car(plateNum, model, baseRate, available, seats));
    }

    public void addMotorcycle(String plateNum, String model, double baseRate, boolean available, int cc) {
        vehicles.add(new Motorcycle(plateNum, model, baseRate, available, cc));
    }

    public void addVan(String plateNum, String model, double baseRate, boolean available, double cargoCapacity) {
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