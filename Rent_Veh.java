import java.util.ArrayList;

public class Rent_Veh {
    void rent(ArrayList<Vehicle> vehicles, String foundplate, int numofdays) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNum().equalsIgnoreCase(foundplate)) {
                if (v.isAvailable()) {
                    double tot_rate = v.getBaseRate() * numofdays;
                    v.setAvailable(false);
                    System.out.println("Total Rental Cost:\t\t" + tot_rate);
                    System.out.println("Availability Status:\tRented");
                } else {
                    System.out.println("Vehicle Not Available At The Moment!");
                }
                return;
            }
        }
        System.out.println("Vehicle Not Found in the Roster!");
    }
}