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
            try {
                res = Double.parseDouble(input.trim());
                if (res>0) {
                    Again = false;
                } else {
                    System.out.println("Invalid base rate. Must be a valid number and greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid base rate. Must be a valid number and greater than zero.");
            }
        }

        return res;
    }

    public static boolean isPlateNumforCar(ArrayList<String> existingplatenum, String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        String trimmed = input.trim().toUpperCase();

        if (!trimmed.matches("^[A-Z]{3}[\\s-]?[0-9]{4}$")) {
            return false;
        }

        for (String s : existingplatenum) {
            if (s.equalsIgnoreCase(trimmed)) {
                return false;
            }
        }

        return true;
    }

    public static String getPlateNumforCar(Scanner sc, String prompt, ArrayList<String> existingplatenum) {
        String res = "";
        boolean again = true;
        while (again) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isPlateNumforCar(existingplatenum, input)) {
                res = input.trim();
                again = false;
            } else {
                System.out.println("Invalid or already-existing plate number.");
            }
        }
        return res;
    }

    public static boolean isPlateNumforMotor(ArrayList<String> existingplatenum, String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        String trimmed = input.trim().toUpperCase();

        if (!trimmed.matches("^[A-Z]{2}[\\s-]?[0-9]{5}$")) {
            return false;
        }

        for (String s : existingplatenum) {
            if (s.equalsIgnoreCase(trimmed)) {
                return false;
            }
        }

        return true;
    }

    public static String getPlateNumforMotor(Scanner sc, String prompt, ArrayList<String> existingplatenum) {
        String res = "";
        boolean again = true;
        while (again) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isPlateNumforMotor(existingplatenum, input)) {
                res = input.trim();
                again = false;
            } else {
                System.out.println("Invalid or already-existing plate number.");
            }
        }
        return res;
    }

    public static boolean isValidPlateNum(ArrayList<String> existingplatenum, String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        String trimmed = input.trim().toUpperCase();

        String[] validPatterns = {
                "^[A-Z]{3}[\\s-]?[0-9]{4}$", // car / van
                "^[A-Z]{2}[\\s-]?[0-9]{5}$", // motorcycle
        };

        for (String pattern : validPatterns) {
            if (trimmed.matches(pattern)) {
                return true;
            }
        }

        return false;
    }

    // Used for RENTING/RETURNING: just needs to look like a real plate,
    // it does NOT need to be unique (it should already exist in the roster).
    public static String getValidPlateNum(Scanner sc, String prompt) {
        String res = "";
        boolean again = true;
        while (again) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidPlateNum(new ArrayList<String>(), input)) {
                res = input.trim().toUpperCase();
                again = false;
            } else {
                System.out.println("Invalid plate number format.");
            }
        }
        return res;
    }

    public static boolean isValidInteger(String input) {
        if (input == null || input.trim().isEmpty()) return false;
        return input.trim().matches("\\d+");
    }

    public static int getValidInt(Scanner sc, String prompt, int minlimit, int maxlimit) {
        int result = 0;
        boolean isAgain = true;
        while (isAgain) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidInteger(input)) {
                result = Integer.parseInt(input.trim());
                if (result >= minlimit && result <= maxlimit) {
                    isAgain = false;
                } else {
                    System.out.println("Invalid input. Must be between " + minlimit + " and " + maxlimit + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean exit = true;
        String veh_type;
        String plate_num = "";
        String mod;
        double baseperday;
        int carseats = 0;
        int cc = 0;
        double cargo = 0;
        int counter =0;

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
                    counter+=1;
                    veh_type = getValidType(sc, "Enter vehicle type: ", "Car|Van|Motorcycle");

                    if (veh_type.equalsIgnoreCase("car")) {
                        plate_num = getPlateNumforCar(sc, "Enter plate number(LLL-DDDD; allow spaces/no space): ", adder.getPlateNumbers()).toUpperCase();
                        carseats = getValidInt(sc, "Enter the number of car seats: ", 1, 8);
                        mod = getValidString(sc, "Enter the model of the vehicle: ").toUpperCase();
                        baseperday = getValidBase(sc, "Enter the base rate per day: ");
                        adder.addCar(plate_num, mod, baseperday, true, carseats);

                    } else if (veh_type.equalsIgnoreCase("motorcycle")) {
                        plate_num = getPlateNumforMotor(sc, "Enter plate number(LL-DDDDD; allow spaces/no space): ", adder.getPlateNumbers()).toUpperCase();
                        cc = getValidInt(sc, "Enter the CC for motorcycle: ", 400, 2458);
                        mod = getValidString(sc, "Enter the model of the vehicle: ").toUpperCase();
                        baseperday = getValidBase(sc, "Enter the base rate per day: ");
                        adder.addMotorcycle(plate_num, mod, baseperday, true, cc);

                    } else if (veh_type.equalsIgnoreCase("van")) {
                        plate_num = getPlateNumforCar(sc, "Enter plate number(LLL-DDDD; allow spaces/no space): ", adder.getPlateNumbers()).toUpperCase();
                        cargo = getValidBase(sc, "Enter the cargo capacity (kg) for the van: ");
                        mod = getValidString(sc, "Enter the model of the vehicle: ").toUpperCase();
                        baseperday = getValidBase(sc, "Enter the base rate per day: ");
                        adder.addVan(plate_num, mod, baseperday, true, cargo);
                    }

                    System.out.println("=====================\n");
                    break;

                case 2:
                    System.out.println("\n=== VEHICLE ROSTER ===");
                    viewer.showAll(adder.getVehicles());
                    System.out.println("=====================\n");
                    break;

                case 3:
                    System.out.println("\n=== RENT A VEHICLE ====");
                    if (counter==0) {
                        System.out.println("No Vehicles Added for Rent!");
                        System.out.println("=====================\n");
                        break;
                    }
                    renter.rent(adder.getVehicles(), sc);
                    System.out.println("=====================\n");
                    break;

                case 4:
                    System.out.println("\n=== RETURN A VEHICLE ===");
                    if (counter==0) {
                        System.out.println("No Vehicles Added for Returning!");
                        System.out.println("=====================\n");
                        break;
                    }
                    returner.ret_veh(adder.getVehicles(), sc);
                    break;

                case 5:
                    System.out.println("Thank you for using our service!");
                    exit = false;
                    break;
            }
        }
    }
}