package org.example;

import java.io.*;

public class AddEventCommand implements Command {
    private final String[] tokens;
    private final Database data;
    private final PrintWriter out;
    private final int lineNumber;

    public AddEventCommand(String[] tokens, Database data, PrintWriter out, int lineNumber) {
        this.tokens = tokens;
        this.data = data;
        this.out = out;
        this.lineNumber = lineNumber;
    }

    @Override
    public void execute() {
        try {
            String alertTypeStr = tokens[1];
            String severityStr = tokens[2];
            String ip = tokens[3];
            String message = tokens[4];

            AlertType type = AlertType.valueOf(alertTypeStr);
            Severity severity = Severity.valueOf(severityStr);

            Alert alert = new Alert(type, severity, message, ip);

            data.addAlert(alert); // observer

            out.println("ADD EVENT: " + ip + ": type = " + type + " && severity = " + severity + " && message = " + message);
        } catch (MissingIpAddressException e) {
            out.println("ADD EVENT: " + e.getMessage() + " ## line no: " + lineNumber);
        } catch (IllegalArgumentException e) {
            out.println("ADD EVENT: Invalid type or severity ## line no: " + lineNumber);
        } catch (IndexOutOfBoundsException e) {
            out.println("ADD EVENT: Missing parameters ## line no: " + lineNumber);
        } catch (Exception e) {
            out.println("ADD EVENT: Unexpected error ## line no: " + lineNumber);
        }
    }
}
