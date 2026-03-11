package org.example;

import javax.swing.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        for(int j = 1; j < args.length; j++) {
            String inputFile = args[j] + ".in";
            String outputFile = args[j] + ".out";

            Database data = Database.getInstance(); // singleton
            UserFactory factory = new UserFactory(); // factory

            try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
                 PrintWriter out = new PrintWriter(new FileWriter(outputFile))) {

                String line;
                int lineNumber = -1;

                while ((line = br.readLine()) != null) {
                    lineNumber++;
                    if (lineNumber == 0) {
                        continue;
                    }

                    if (line.trim().isEmpty()) {
                        continue;
                    }

                    String[] tokens = line.split("\\|");
                    for (int i = 0; i < tokens.length; i++) {
                        tokens[i] = tokens[i].trim();
                    }

                    //command + factory
                    Command cmd = CommandFactory.createCommand(tokens[0], tokens, data, factory, out, lineNumber);
                    if (cmd != null) {
                        cmd.execute();
                    } else {
                        out.println("Unknown command: " + tokens[0] + " ## line no: " + lineNumber);
                    }
                }

            } catch (IOException e) {
                System.err.println("Error reading/writing files: " + e.getMessage());
            }
        }
    }
}