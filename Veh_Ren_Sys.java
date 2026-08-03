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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean exit = true;

        while (exit) {
            System.out.println("=== VEHICLE RENTAL SYSTEM ===");

            System.out.println("""
                    [1] Add Vehicle
                    [2] View Roster
                    [3] Rent Vehicle
                    [4] Return Vehicle
                    [5] Exit""");
            Add_Veh adder = new Add_Veh();

            int choice = getValidChoice(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    try {
                        adder.add()
                    }
            }
        }
    }
}
