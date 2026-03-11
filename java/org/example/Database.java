package org.example;

import java.io.IOException;
import java.util.*;

public class Database {
    private static Database instance;

    private final Set<Server> servers = new HashSet<>();
    private final Set<ResourceGroup> resourceGroups = new HashSet<>();
    private final Set<Alert> alerts = new HashSet<>();

    private Database() {}

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void addServer(Server server) {
        servers.add(server);
    }

    public void addResourceGroup(ResourceGroup group) {
        resourceGroups.add(group);
    }

    public ResourceGroup findResourceGroup(String ip) throws MissingIpAddressException {
        if (ip.isEmpty() || ip.trim().isEmpty()) {
            throw new MissingIpAddressException("Server IP Address was not provided.");
        }
        for (ResourceGroup group : resourceGroups) {
            if (group.getIpAddress().equals(ip)) {
                return group;
            }
        }
        return null;
    }

    public void removeGroup(ResourceGroup group) throws MissingIpAddressException {
        resourceGroups.remove(group);
    }

    public void addAlert(Alert alert) throws MissingIpAddressException {
        alerts.add(alert);
        notifyObservers(alert);
    }
    private void notifyObservers(Alert alert) throws MissingIpAddressException {
        ResourceGroup group = findResourceGroup(alert.getIpAddress());
        if (group != null) {
            group.update(alert);
        }
    }

}
