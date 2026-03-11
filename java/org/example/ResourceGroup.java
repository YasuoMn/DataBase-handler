package org.example;

import java.util.*;

public class ResourceGroup implements AlertObserver {
    private final List<User> members = new ArrayList<>();
    private final String ipAddress;

    public ResourceGroup(String ipAddress) throws MissingIpAddressException {
        if (ipAddress == null || ipAddress.trim().isEmpty()) {
            throw new MissingIpAddressException("Server IP Address was not provided.");
        }
        this.ipAddress = ipAddress;
    }

    @Override
    public void update(Alert alert) {
        for (User member : members) {
            member.addAlert(alert);
        }
    }

    public void addMember(User member) {
        members.add(member);
    }

    public List<User> getMembers() {
        return members;
    }

    public void removeMember(User member) {
        members.remove(member);
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public User  findUserByParams(String username, String role) {
        for (User user : members) {
            if(user.getName().equals(username) && user.getRole().equals(role)) {
                return user;
            }
        }
        return null;
    }
}
