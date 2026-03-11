package org.example;

import java.io.PrintWriter;

public class RemoveGroupCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final PrintWriter out;
    private final int lineNumber;

    public RemoveGroupCommand(String[] tokens, Database data, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        ResourceGroup toRemove = null;
        try {
            toRemove = data.findResourceGroup(tokens[1]);
            if (toRemove == null) {
                out.println("REMOVE GROUP: Group not found: ipAddress = " + tokens[1]);
            } else {
                data.removeGroup(toRemove);
                out.println("REMOVE GROUP: " + tokens[1]);
            }
        } catch (MissingIpAddressException | IndexOutOfBoundsException e) {
            out.println("REMOVE GROUP: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber);
        }
    }
}
