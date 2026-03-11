package org.example;

import java.io.PrintWriter;

public class AddGroupCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final PrintWriter out;
    private final int lineNumber;

    public AddGroupCommand(String[] tokens, Database data, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        try {
            ResourceGroup group = new ResourceGroup(tokens[1]);
            data.addResourceGroup(group);
            out.println("ADD GROUP: " + group.getIpAddress());
        } catch (MissingIpAddressException | IndexOutOfBoundsException e) {
            out.println("ADD GROUP: MissingIpAddressException: Server IP Address was not provided. ## line no: " + lineNumber);
        }
    }
}

