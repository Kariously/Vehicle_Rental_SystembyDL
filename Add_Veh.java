import java.io.IOException;
import java.util.ArrayList;

public class Add_Veh {
    private ArrayList<String> veh_type = new ArrayList<String>();
    private ArrayList<String> plate_num = new ArrayList<String>();
    private ArrayList<String> mod = new ArrayList<String>();
    private ArrayList<Double> baseperday = new ArrayList<Double>();
    private ArrayList<Boolean> avail = new ArrayList<Boolean>();

    private boolean isValidString(String input) {
        if (input==null || input.trim().isEmpty()) {
            return false;
        }

        return input.trim().matches("[a-zA-Z]+");
    }

    private String getValidString(String fin) {
        String res = "";
        boolean Again = true;
        while (Again) {
            String input = fin;
            if (isValidString(input)) {
                res = input.trim();
                Again = false;
            } else {
                System.out.println("Invalid input. Enter a valid string.");
            }
        }

        return res;
    }

    private double getValidBase (double fin) {
        double res = 0;
        boolean Again = true;
        while (Again) {
            res = fin;
            if (res>0) {
                Again = false;
            } else {
                System.out.println("Invalid base rate. Must be a valid number and greater than zero.");
            }
        }

        return res;
    }

    public void add(String veh_type, String plate_num, String mod, double baseperday, boolean avail) {
        try {
            this.veh_type.add(getValidString(veh_type));
            this.plate_num.add(plate_num);
            this.mod.add(getValidString(mod));
            this.baseperday.add(getValidBase(baseperday));
            this.avail.add(avail);
        } catch (Exception e) {
            System.out.println("Unable to add vehicle. Try again!");
        }
    }

    public ArrayList<String> getType() {
        return veh_type;
    }

    public ArrayList<String> getPlate() {
        return plate_num;
    }

    public ArrayList<String> getModel() {
        return mod;
    }

    public ArrayList<Double> getBasePerDay() {
        return baseperday;
    }

    public ArrayList<Boolean> getAvail() {
        return avail;
    }
}
