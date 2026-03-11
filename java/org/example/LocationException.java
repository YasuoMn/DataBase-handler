package org.example;

public class LocationException extends Exception {
    public LocationException(String message) {
        super("LocationException: " + message);
    }
}
