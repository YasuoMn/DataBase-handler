package org.example;

import java.io.PrintWriter;

public class FindGroupCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final PrintWriter out;
    private final int lineNumber;

    public FindGroupCommand(String[] tokens, Database data, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        ResourceGroup g = null;
        try {
            g = data.findResourceGroup(tokens[1]);
            if (g == null) {
                out.println("FIND GROUP: Group not found: ipAddress = " + tokens[1]);
            } else {
                out.println("FIND GROUP: " + tokens[1]);
            }
        } catch (MissingIpAddressException | IndexOutOfBoundsException e) {
            out.println("FIND GROUP: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber);
        }
    }
}
