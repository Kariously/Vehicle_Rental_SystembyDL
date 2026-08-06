import java.util.ArrayList;

public class Return_Veh {
    void ret_veh(ArrayList<String> plate, ArrayList<Boolean> avail, String foundplate) {
        for (int i=0;i< plate.size();i++) {
            if (plate.get(i).equalsIgnoreCase(foundplate) && avail.get(i) == false) {
                System.out.println("Vehicle Successfully Returned!");
                System.out.println("Thank you for using our service!\n");
            } else if (plate.get(i).equalsIgnoreCase(foundplate) && avail.get(i) == true) {
                System.out.println("Vehicle is not rented at the moment.\n");
            } else {
                System.out.println("Vehicle not found!\n");
            }
        }
    }
}
