import java.util.ArrayList;

public class View_Veh {

    private String center(String s, int width) {
        int padding = width - s.length();
        int padLeft = padding / 2;
        int padRight = padding - padLeft;
        return " ".repeat(padLeft) + s + " ".repeat(padRight);
    }

    public void showAll(ArrayList<Vehicle> vehicles) {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the roster yet.");
            return;
        }

        String typeHeader = "Type";
        String plateHeader = "Plate Number";
        String modelHeader = "Model";
        String baseHeader = "Base Rate/Day";
        String availHeader = "Available";
        String extraHeader = "Details";

        int typewidth = typeHeader.length();
        int platewidth = plateHeader.length();
        int modwidth = modelHeader.length();
        int basewidth = baseHeader.length();
        int availwidth = availHeader.length();
        int extrawidth = extraHeader.length();

        for (Vehicle v : vehicles) {
            typewidth = Math.max(typewidth, v.getType().length());
            platewidth = Math.max(platewidth, v.getPlateNum().length());
            modwidth = Math.max(modwidth, v.getModel().length());

            String baseStr = String.format("%.2f", v.getBaseRate());
            basewidth = Math.max(basewidth, baseStr.length());

            String availStr = v.isAvailable() ? "YES" : "RENTED";
            availwidth = Math.max(availwidth, availStr.length());

            extrawidth = Math.max(extrawidth, v.getExtraInfo().length());
        }

        String headerRow = "| " + center(typeHeader, typewidth) + " | " + center(plateHeader, platewidth)
                + " | " + center(modelHeader, modwidth) + " | " + center(baseHeader, basewidth)
                + " | " + center(availHeader, availwidth) + " | " + center(extraHeader, extrawidth) + " |";

        String separator = "-".repeat(headerRow.length());

        System.out.println(separator);
        System.out.println(headerRow);
        System.out.println(separator);

        for (Vehicle v : vehicles) {
            String baseStr = String.format("%.2f", v.getBaseRate());
            String availStr = v.isAvailable() ? "YES" : "RENTED";

            String row = "| " + center(v.getType(), typewidth) + " | " + center(v.getPlateNum(), platewidth)
                    + " | " + center(v.getModel(), modwidth) + " | " + center(baseStr, basewidth)
                    + " | " + center(availStr, availwidth) + " | " + center(v.getExtraInfo(), extrawidth) + " |";

            System.out.println(row);
        }

        System.out.println(separator);
        System.out.println();
    }

    public void showAvailable(ArrayList<Vehicle> vehicles) {
        ArrayList<Vehicle> filtered = new ArrayList<Vehicle>();
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                filtered.add(v);
            }
        }

        System.out.println("--- Available Vehicles ---");
        if (filtered.isEmpty()) {
            System.out.println("No vehicles are currently available.");
            System.out.println();
            return;
        }
        showAll(filtered);
    }

    public void showUnavailable(ArrayList<Vehicle> vehicles) {
        ArrayList<Vehicle> filtered = new ArrayList<Vehicle>();
        for (Vehicle v : vehicles) {
            if (!v.isAvailable()) {
                filtered.add(v);
            }
        }

        System.out.println("--- Rented Vehicles ---");
        if (filtered.isEmpty()) {
            System.out.println("No vehicles are currently rented out.");
            System.out.println();
            return;
        }
        showAll(filtered);
    }
}