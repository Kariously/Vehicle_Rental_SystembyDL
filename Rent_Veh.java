import java.util.ArrayList;

public class Rent_Veh {
    void rent(ArrayList<String> plate, ArrayList<Double> baserate, ArrayList<Boolean> avail, String foundplate, int numofdays) {
        for (int i=0;i< plate.size();i++) {
            if (plate.get(i).equalsIgnoreCase(foundplate) && avail.get(i) == true) {
                double tot_rate = baserate.get(i)*numofdays;
                avail.set(i, false);
                System.out.println("Total Rental Cost:\t\t" + tot_rate);
                System.out.println("Availability Status:\tRented");
            } else if (plate.get(i).equalsIgnoreCase(foundplate) && avail.get(i)==false) {
                System.out.println("Vehicle Not Available At The Moment!");
            } else {
                System.out.println("Vehicle Not Found in the Roster!");
            }
        }
    }
}
