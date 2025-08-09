package com.cashin.capmt.serverdiscorvery.properties;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

@Component
public class DiscoveryAnnouncer {
    private final DiscoveryProperties props;

    public DiscoveryAnnouncer(DiscoveryProperties props) { this.props = props; }

    @PostConstruct
    public void start() {
        if (!props.isEnabled() || !"server".equalsIgnoreCase(props.getRole())) return;

        new Thread(() -> {
            try (MulticastSocket socket = new MulticastSocket()) {
                InetAddress group = InetAddress.getByName(props.getMulticast().getGroup());
                byte[] buf = props.getMessage().getBytes();
                while (true) {
                    DatagramPacket p = new DatagramPacket(buf, buf.length, group, props.getMulticast().getPort());
                    socket.send(p);
                    Thread.sleep(props.getAnnounceIntervalMs());
                }
            } catch (Exception e) { e.printStackTrace(); }
        }, "discovery-announcer").start();
    }
}
