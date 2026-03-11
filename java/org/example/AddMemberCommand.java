package org.example;

import java.io.*;

public class AddMemberCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final UserFactory factory;
    private final PrintWriter out;
    private final int lineNumber;

    public AddMemberCommand(String[] tokens, Database data, UserFactory factory, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.factory = factory;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        try {
            String ip = tokens[1];
            String name = tokens[2];
            String role = tokens[3];
            String email = tokens.length > 4 ? tokens[4] : "";
            String department = tokens.length > 5 ? tokens[5] : "";
            Integer clearance = null;

            if ("Admin".equals(role) && tokens.length > 6 && !tokens[6].trim().isEmpty()) {
                try {
                    clearance = Integer.parseInt(tokens[6].trim());
                } catch (NumberFormatException ex) {
                    clearance = null;
                }
            }

            ResourceGroup team = data.findResourceGroup(ip);
            if (team == null) {
                out.println("ADD MEMBER: Group not found: ipAddress = " + ip);
                return;
            }

            User newMember = factory.createUserByRole(name, role, email, department, clearance);

            team.addMember(newMember);

            out.println("ADD MEMBER: " + ip + ": name = " + newMember.getName() + " && role = " + newMember.getRole());

        } catch (MissingIpAddressException e) {
            out.println("ADD MEMBER: " + e.getMessage() + " ## line no: " + lineNumber);
        } catch (UserException e) {
            out.println("ADD MEMBER: " + e.getMessage() + " ## line no: " + lineNumber);
        } catch (NumberFormatException e) {
            out.println("ADD MEMBER: Invalid numeric value ## line no: " + lineNumber);
        } catch (Exception e) {
            out.println("ADD MEMBER: Unexpected error: " + e.getMessage() + " ## line no: " + lineNumber);
        }
    }
}
