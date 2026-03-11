package org.example;

import java.io.PrintWriter;

public class CommandFactory {
    public static Command createCommand(String commandName, String[] tokens, Database data, UserFactory factory, PrintWriter out, int lineNumber) {
        return switch (commandName) {
            case "ADD SERVER" -> new AddServerCommand(tokens, data, factory, out, lineNumber);
            case "ADD GROUP" -> new AddGroupCommand(tokens, data, out, lineNumber);
            case "FIND GROUP" -> new FindGroupCommand(tokens, data, out, lineNumber);
            case "REMOVE GROUP" -> new RemoveGroupCommand(tokens, data, out, lineNumber);
            case "ADD MEMBER" -> new AddMemberCommand(tokens, data, factory, out, lineNumber);
            case "REMOVE MEMBER" -> new RemoveMemberCommand(tokens, data, out, lineNumber);
            case "FIND MEMBER" -> new FindMemberCommand(tokens, data, out, lineNumber);
            case "ADD EVENT" -> new AddEventCommand(tokens, data, out, lineNumber);
            default -> null;
        };
    }
}
