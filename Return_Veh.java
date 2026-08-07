import java.util.ArrayList;
import java.util.Scanner;

public class Return_Veh {
    void ret_veh(ArrayList<Vehicle> vehicles, Scanner sc) {
        View_Veh viewer = new View_Veh();
        viewer.showUnavailable(vehicles);

        String foundplate = Veh_Ren_Sys.getValidPlateNum(sc, "Enter plate number: ");

        for (Vehicle v : vehicles) {
            if (v.getPlateNum().equalsIgnoreCase(foundplate)) {
                if (!v.isAvailable()) {
                    v.setAvailable(true);
                    System.out.println("Vehicle Successfully Returned!");
                    System.out.println("Thank you for using our service!\n");
                } else {
                    System.out.println("Vehicle is not rented at the moment.\n");
                }
                return;
            }
        }
        System.out.println("Vehicle not found!\n");
    }
}