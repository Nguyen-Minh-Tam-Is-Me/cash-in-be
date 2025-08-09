package com.cashin.capmt.serverdiscorvery.properties;
import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "discovery")
public class DiscoveryProperties {
    private boolean enabled = true;
    private String role = "server";
    private Multicast multicast = new Multicast();
    private long announceIntervalMs = 2000;
    private String message = "SERVER:127.0.0.1:8080";

    // getters/setters

    public static class Multicast {
        private String group = "230.0.0.0";
        private int port = 4446;

        public String getGroup() {
            return group;
        }

        public int getPort() {
            return port;
        }

        public void setGroup(String group) {
            this.group = group;
        }

        public void setPort(int port) {
            this.port = port;
        }
        // getters/setters
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getRole() {
        return role;
    }

    public Multicast getMulticast() {
        return multicast;
    }

    public long getAnnounceIntervalMs() {
        return announceIntervalMs;
    }

    public String getMessage() {
        return message;
    }

    public void setMulticast(Multicast multicast) {
        this.multicast = multicast;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setAnnounceIntervalMs(long announceIntervalMs) {
        this.announceIntervalMs = announceIntervalMs;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}