package org.example;

public class Location {
    private String country;      // obligatoriu
    private String city;         // opțional
    private String address;      // opțional
    private Double latitude;     // opțional
    private Double longitude;    // opțional

    public Location() {}

    public Location(String country,  String city, String address, Double latitude, Double longitude) throws LocationException {
        if (country == null || country.trim().isEmpty()) {
            throw new LocationException("Country is missing.");
        }
        this.country = country;
        if (city != null || !city.trim().isEmpty()) {
            this.city = city;
        }
        if (address != null || !address.trim().isEmpty()) {
            this.address = address;
        }
        if (latitude != null && longitude != null) {
            this.latitude = latitude;
        }
    }

    // getters + setters
    public String getCountry() { return country; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public void setCountry(String token) { this.country = token; }
}