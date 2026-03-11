package org.example;

import java.io.PrintWriter;

public class AddServerCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final UserFactory factory;
    private final PrintWriter out;
    private final int lineNumber;

    public AddServerCommand(String[] tokens, Database data, UserFactory factory, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.factory = factory;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        String ipAddress = tokens.length > 2 ? tokens[2] : "";
        String hostname = tokens.length > 1 ? tokens[1] : "";

        ServerStatus status = null;
        if (tokens.length > 3 && !tokens[3].isEmpty()) {
            try {
                status = ServerStatus.valueOf(tokens[3]);
            } catch (IllegalArgumentException e) {
                out.println("ADD SERVER: Invalid status '" + tokens[3] + "' ## line no: " + lineNumber);
                return;
            }
        }

        // Location
        Location location = null;
        String country = tokens.length > 4 ? tokens[4] : "";
        String city = tokens.length > 5 ? tokens[5] : null;
        String address = tokens.length > 6 ? tokens[6] : null;

        Double lat = null;
        Double lon = null;

        if (tokens.length > 7 && !tokens[7].isEmpty()) {
            try {
                lat = Double.parseDouble(tokens[7]);
            } catch (NumberFormatException e) {
                out.println("ADD SERVER: Invalid latitude '" + tokens[7] + "' ## line no: " + lineNumber);
                return;
            }
        }

        if (tokens.length > 8 && !tokens[8].isEmpty()) {
            try {
                lon = Double.parseDouble(tokens[8]);
            } catch (NumberFormatException e) {
                out.println("ADD SERVER: Invalid longitude '" + tokens[8] + "' ## line no: " + lineNumber);
                return;
            }
        }

        try {
            location = new Location(country, city, address, lat, lon);
        } catch (LocationException e) {
            out.println("ADD SERVER: " + e.getMessage() + " ## line no: " + lineNumber);
            return;
        }

        // User
        User user = null;
        if (tokens.length <= 10 || tokens[10].trim().isEmpty()) {
            out.println("ADD SERVER: User role missing ## line no: " + lineNumber);
            return;
        }

        String userName = tokens.length > 9 ? tokens[9].trim() : "";
        String userRole = tokens[10].trim();
        String userEmail = tokens.length > 11 ? tokens[11].trim() : "";
        String userDept = tokens.length > 12 ? tokens[12].trim() : "";
        Integer clearance = null;

        if ("Admin".equals(userRole) && tokens.length > 13 && !tokens[13].trim().isEmpty()) {
            try {
                clearance = Integer.parseInt(tokens[13].trim());
            } catch (NumberFormatException e) {
                out.println("ADD SERVER: Invalid clearance level ## line no: " + lineNumber);
                return;
            }
        }

        try {
            user = factory.createUserByRole(userName, userRole, userEmail, userDept, clearance);
        } catch (UserException e) {
            out.println("ADD SERVER: " + e.getMessage() + " ## line no: " + lineNumber);
            return;
        }

        // Creare server
        try {
            Server server = new Server.Builder()
                    .setLineNumber(lineNumber)
                    .doAll(ipAddress, location, user, hostname,
                            status,
                            tokens.length > 14 && !tokens[14].isEmpty() ? Integer.parseInt(tokens[14]) : null,
                            tokens.length > 15 && !tokens[15].isEmpty() ? Integer.parseInt(tokens[15]) : null,
                            tokens.length > 16 && !tokens[16].isEmpty() ? Integer.parseInt(tokens[16]) : null)
                    .buildIt();

            data.addServer(server);
            out.println("ADD SERVER: " + server.getIpAddress() + ": " + server.getStatus());
        } catch (MissingIpAddressException | UserException | LocationException e) {
            out.println("ADD SERVER: " + e.getMessage() + " ## line no: " + lineNumber);
        } catch (NumberFormatException e) {
            out.println("ADD SERVER: Invalid numeric value (cpu/ram/storage) ## line no: " + lineNumber);
        } catch (Exception e) {
            out.println("ADD SERVER: Unexpected error ## line no: " + lineNumber);
        }
    }
}
