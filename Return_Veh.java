import java.util.ArrayList;
import java.util.Scanner;

public class Return_Veh {
    void ret_veh(ArrayList<Vehicle> vehicles, Scanner sc) {

        String foundplate = Veh_Ren_Sys.getValidPlateNum(sc, "Enter plate number: ");

        for (Vehicle v : vehicles) {
            if (v.getPlateNum().equalsIgnoreCase(foundplate)) {
                if (!v.isAvailable()) {
                    v.setAvailable(true);
                    System.out.println("Vehicle returned successfully!");
                } else {
                    System.out.println("Vehicle was not rented.");
                }
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }
}