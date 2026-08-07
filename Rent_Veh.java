import java.util.ArrayList;
import java.util.Scanner;

public class Rent_Veh {
    void rent(ArrayList<Vehicle> vehicles, Scanner sc) {

        String foundplate = Veh_Ren_Sys.getValidPlateNum(sc, "Enter plate number: ");
        int numofdays = Veh_Ren_Sys.getValidInt(sc, "Enter the number of days for rental (1-31 days): ", 1, 31);

        for (Vehicle v : vehicles) {
            if (v.getPlateNum().equalsIgnoreCase(foundplate)) {
                if (v.isAvailable()) {
                    double tot_rate = v.getBaseRate() * numofdays;

                    if (v instanceof Van) {
                        tot_rate += 500;
                        System.out.println("Driver Fee:\t\t\tPhp 500.00");
                    }

                    v.setAvailable(false);
                    System.out.println("Total Rental Cost:\t\tPhp " + String.format("%.2f", tot_rate));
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