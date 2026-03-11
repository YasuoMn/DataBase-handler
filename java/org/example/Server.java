package org.example;

import java.net.MalformedURLException;

public class Server {
    // obligatorii
    private String ipAddress;
    private Location location;
    private User owner;

    // opționale
    private String hostname;
    private ServerStatus status;
    private Integer cpuCores;
    private Integer ramGb;
    private Integer storageGb;

    public Server(Builder builder) {
        this.ipAddress = builder.ipAddress;
        this.location = builder.location;
        this.owner = builder.owner;
        if  (builder.hostname != null) {
            this.hostname = builder.hostname;
        }
        if (builder.status != null) {
            this.status = builder.status;
        }
        if (builder.cpuCores != null) {
            this.cpuCores = builder.cpuCores;
        }
        if (builder.ramGb != null) {
            this.ramGb = builder.ramGb;
        }
        if (builder.storageGb != null) {
            this.storageGb = builder.storageGb;
        }
    }

    // getters & setters
    public String getIpAddress() { return ipAddress; }
    public Location getLocation() { return location; }
    public User getOwner() { return owner; }

    public String getHostname() { return hostname; }
    public void setHostname(String hostname) { this.hostname = hostname; }
    public ServerStatus getStatus() { return status; }
    public void setStatus(ServerStatus status) { this.status = status; }
    public Integer getCpuCores() { return cpuCores; }
    public void setCpuCores(Integer cpuCores) { this.cpuCores = cpuCores; }
    public Integer getRamGb() { return ramGb; }
    public void setRamGb(Integer ramGb) { this.ramGb = ramGb; }
    public Integer getStorageGb() { return storageGb; }
    public void setStorageGb(Integer storageGb) { this.storageGb = storageGb; }

    static class Builder {
        // obligatorii
        private String ipAddress;
        private Location location;
        private User owner;

        // opționale
        private String hostname;
        private ServerStatus status;
        private Integer cpuCores;
        private Integer ramGb;
        private Integer storageGb;

        int lineNumber;

        public Builder setLineNumber(int lineNumber) {
            this.lineNumber = lineNumber;
            return this;
        }

        public void setIp(String ipAddress) throws MissingIpAddressException {
            if (ipAddress == null || ipAddress.isEmpty()) {
                throw new MissingIpAddressException("Server IP Address was not provided.");
            }
            this.ipAddress = ipAddress;
        }
        public void setLocation(Location location) throws LocationException {
            if (location.getCountry() == null || location.getCountry().isEmpty()) {
                throw new LocationException("Country is missing.");
            }
            this.location = location;
        }
        public void setOwner(User owner) throws UserException {
            if (owner.getName() == null || owner.getName().isEmpty()) {
                throw new UserException("Name and role can't be empty.");
            } else if (owner.getRole() == null || owner.getRole().isEmpty()) {
                throw new UserException("Name and role can't be empty.");
            }
            this.owner = owner;
        }
        public void setHostname(String hostname) throws UserException {
            if(!hostname.isEmpty()) {
                this.hostname = hostname;
            } else {
                throw new UserException("Name and role can't be empty.");
            }
        }
        public void setStatus(ServerStatus status) {
            this.status = status;
        }
        public void setCpuCores(Integer cpuCores) {
            this.cpuCores = cpuCores;
        }
        public void setRamGb(Integer ramGb) {
            this.ramGb = ramGb;
        }
        public void setStorageGb(Integer storageGb) {
            this.storageGb = storageGb;
        }
        public Builder doAll(String ipAddress, Location location, User owner, String hostname, ServerStatus status,
                          Integer cpuCores, Integer ramGb, Integer storageGb) throws UserException, MissingIpAddressException, LocationException {
            setIp(ipAddress);
            setLocation(location);
            setOwner(owner);
            setHostname(hostname);
            setStatus(status);
            setCpuCores(cpuCores);
            setRamGb(ramGb);
            setStorageGb(storageGb);
            return this;
        }
        public Server buildIt() {
            return new Server(this);
        }
    }
}