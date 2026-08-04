import java.util.ArrayList;

public class View_Veh {

    // Centers a string within a given width, padding with spaces on both sides
    private String center(String s, int width) {
        int padding = width - s.length();
        int padLeft = padding / 2;
        int padRight = padding - padLeft;
        return " ".repeat(padLeft) + s + " ".repeat(padRight);
    }

    public void showAll(ArrayList<String> type, ArrayList<String> plate, ArrayList<String> model,
                        ArrayList<Double> baserate, ArrayList<Boolean> avail) {

        if (type.isEmpty()) {
            System.out.println("No vehicles in the roster yet.\n");
            return;
        }

        String typeHeader = "Type";
        String plateHeader = "Plate Number";
        String modelHeader = "Model";
        String baseHeader = "Base Rate/Day";
        String availHeader = "Available";

        int typewidth = typeHeader.length();
        int platewidth = plateHeader.length();
        int modwidth = modelHeader.length();
        int basewidth = baseHeader.length();
        int availwidth = availHeader.length();

        for (int i = 0; i < type.size(); i++) {
            typewidth = Math.max(typewidth, type.get(i).length());
            platewidth = Math.max(platewidth, plate.get(i).length());
            modwidth = Math.max(modwidth, model.get(i).length());

            String baseStr = String.format("%.2f", baserate.get(i));
            basewidth = Math.max(basewidth, baseStr.length());

            String availStr = avail.get(i) ? "Yes" : "No";
            availwidth = Math.max(availwidth, availStr.length());
        }

        // Build header row using center-padding
        String headerRow = "| " + center(typeHeader, typewidth) + " | " + center(plateHeader, platewidth)
                + " | " + center(modelHeader, modwidth) + " | " + center(baseHeader, basewidth)
                + " | " + center(availHeader, availwidth) + " |";

        // Separator matches the ACTUAL header row length, no guesswork
        String separator = "-".repeat(headerRow.length());

        System.out.println(separator);
        System.out.println(headerRow);
        System.out.println(separator);

        for (int i = 0; i < type.size(); i++) {
            String baseStr = String.format("%.2f", baserate.get(i));
            String availStr = avail.get(i) ? "Yes" : "No";

            String row = "| " + center(type.get(i), typewidth) + " | " + center(plate.get(i), platewidth)
                    + " | " + center(model.get(i), modwidth) + " | " + center(baseStr, basewidth)
                    + " | " + center(availStr, availwidth) + " |";

            System.out.println(row);
        }

        System.out.println(separator);
        System.out.println();
    }
}