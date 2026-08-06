import java.util.*;
import java.io.*;

public class Veh_Ren_Sys {

    public static boolean isValidChoice(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        return input.trim().matches("[12345]");
    }

    public static int getValidChoice(Scanner sc, String prompt) {
        int res = 0;
        boolean Again = true;

        while (Again) {
            System.out.print(prompt);
            String input = sc.nextLine();

            if (isValidChoice(input)) {
                res = Integer.parseInt(input.trim());
                Again = false;
            } else {
                System.out.println("Invalid input. Please enter the following numbers (1, 2, 3, 4, or 5)");
            }
        }

        return res;
    }

    public static boolean isValidString(String input) {
        if (input==null || input.trim().isEmpty()) {
            return false;
        }

        return input.trim().matches("[a-zA-Z]+");
    }

    public static String getValidString(Scanner sc, String prompt) {
        String res = "";
        boolean Again = true;
        while (Again) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidString(input)) {
                res = input.trim();
                Again = false;
            } else {
                System.out.println("Invalid input. Enter a valid string.");
            }
        }

        return res;
    }

    public static boolean isValidType(String input, String allowedTypes) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        String trimmed = input.trim();
        String capitalized = trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1).toLowerCase();

        return capitalized.matches(allowedTypes);
    }

    public static String getValidType(Scanner sc, String prompt, String allowedTypes) {
        String res = "";
        boolean Again = true;
        while (Again) {
            String input = getValidString(sc, prompt);
            if (isValidType(input, allowedTypes)) {
                res = input.trim();
                Again = false;
            } else {
                System.out.println("Invalid input. Enter the allowed vehicle types (Car, Motorcycle, or Van).\n");
            }
        }

        return res;
    }

    public static double getValidBase (Scanner sc, String prompt) {
        double res = 0;
        boolean Again = true;
        while (Again) {
            System.out.print(prompt);
            String input = sc.nextLine();
            res = Double.parseDouble(input);;
            if (res>0) {
                Again = false;
            } else {
                System.out.println("Invalid base rate. Must be a valid number and greater than zero.");
            }
        }

        return res;
    }

    public static boolean isPlateNum(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        return input.trim().matches("")
    }

    public static boolean getAvailability(Scanner sc, String prompt) {
        boolean res = false;
        boolean again = true;
        while (again) {
            System.out.print(prompt);
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("y")) {
                res = true;
                again = false;
            } else if (input.equals("n")) {
                res = false;
                again = false;
            } else {
                System.out.println("Enter Y/N only.");
            }

        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean exit = true;
        String veh_type;
        String plate_num;
        String mod;
        double baseperday;
        boolean avail;
        String placeplate;
        int numofdays;
        Add_Veh adder = new Add_Veh();
        View_Veh viewer = new View_Veh();
        Rent_Veh renter = new Rent_Veh();
        Return_Veh returner = new Return_Veh();
        while (exit) {
            System.out.println("=== VEHICLE RENTAL SYSTEM ===");

            System.out.println("""
                    [1] Add Vehicle
                    [2] View Roster
                    [3] Rent Vehicle
                    [4] Return Vehicle
                    [5] Exit""");

            int choice = getValidChoice(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    System.out.println("\n=== ADD VEHICLE ===");
                    veh_type = getValidType(sc, "Enter vehicle type: ", "Car|Vehicle|Motorcycle");
                    System.out.print("Enter plate number: ");
                    plate_num = sc.nextLine();
                    mod = getValidString(sc, "Enter the model of the car: ");
                    baseperday = getValidBase(sc, "Enter the base rate per day: ");
                    avail = getAvailability(sc, "Is it available? (Enter Y/N): ");
                    adder.add(veh_type, plate_num, mod, baseperday, avail);
                    System.out.println("=====================\n");
                    break;
                case 2:
                    System.out.println("\n=== VEHICLE ROSTER ===");
                    viewer.showAll(adder.getType(), adder.getPlate(), adder.getModel(), adder.getBasePerDay(), adder.getAvail());
                    System.out.println("=====================\n");
                    break;
                case 3:
                    System.out.println("\n=== RENT A VEHICLE ====");
                    placeplate = sc.nextLine();
                    numofdays = sc.nextInt();
                    renter.rent(adder.getPlate(), adder.getBasePerDay(), adder.getAvail(), placeplate, numofdays);
                    System.out.println("=====================\n");
                    break;
                case 4:
                    System.out.println("\n=== RETURN A VEHICLE ===");
                    placeplate = sc.nextLine();
                    returner.ret_veh(adder.getPlate(), adder.getAvail(), placeplate);
                    break;
            }
        }
    }
}
