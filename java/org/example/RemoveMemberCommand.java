package org.example;

import java.io.*;

public class RemoveMemberCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final PrintWriter out;
    private final int lineNumber;

    public RemoveMemberCommand(String[] tokens, Database data, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        try {
            String ip = tokens[1];
            String name = tokens.length > 2 ? tokens[2] : "";
            String role = tokens.length > 3 ? tokens[3] : "";

            ResourceGroup team = data.findResourceGroup(ip);
            if (team == null) {
                out.println("REMOVE MEMBER: Group not found: ipAddress = " + ip);
                return;
            }

            if (name.isEmpty() || role.isEmpty()) {
                throw new UserException("Name and role can't be empty.");
            }

            User member = team.findUserByParams(name, role);
            if (member == null) {
                out.println("REMOVE MEMBER: Member not found: ipAddress = " + ip + ": name = " + name + " && role = " + role);
            } else {
                team.removeMember(member);
                out.println("REMOVE MEMBER: " + ip + ": name = " + member.getName() + " && role = " + member.getRole());
            }
        } catch (MissingIpAddressException | UserException e) {
            out.println("REMOVE MEMBER: " + e.getMessage() + " ## line no: " + lineNumber);
        } catch (IndexOutOfBoundsException e) {
            out.println("REMOVE MEMBER: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber);
        }
    }
}
