package com.cashin.capmt.serverdiscorvery.properties;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.net.*;

@Component
public class DiscoveryListener {
    private final DiscoveryProperties props;

    public DiscoveryListener(DiscoveryProperties props) { this.props = props; }
    @PostConstruct
    void logRole() {
        System.out.println(">>> discovery.role = " + props.getRole());
    }
    @PostConstruct
    public void start() {
        if (!props.isEnabled() || !"client".equalsIgnoreCase(props.getRole())) return;

        new Thread(() -> {
            try (MulticastSocket socket = new MulticastSocket(props.getMulticast().getPort())) {
                InetAddress group = InetAddress.getByName(props.getMulticast().getGroup());
                socket.joinGroup(group);
                byte[] buf = new byte[512];
                while (true) {
                    DatagramPacket packet = new DatagramPacket(buf, buf.length);
                    socket.receive(packet);
                    String msg = new String(packet.getData(), 0, packet.getLength());
                    System.out.println("Found server: " + msg);
                    // TODO: parse "SERVER:ip:port" và kết nối TCP
                }
            } catch (Exception e) { e.printStackTrace(); }
        }, "discovery-listener").start();
    }
}
