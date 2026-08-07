import java.util.ArrayList;
import java.util.Scanner;

public class Rent_Veh {
    void rent(ArrayList<Vehicle> vehicles, Scanner sc) {
        View_Veh viewer = new View_Veh();
        viewer.showAvailable(vehicles);

        String foundplate = Veh_Ren_Sys.getValidPlateNum(sc, "Enter plate number: ");
        int numofdays = Veh_Ren_Sys.getValidInt(sc, "Enter the number of days for rental (1-31 days): ", 1, 31);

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