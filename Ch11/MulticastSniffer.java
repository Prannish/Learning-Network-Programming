import java.net.*;

public class MulticastSniffer {
    public static void main(String[] args) throws Exception {
        InetAddress group = InetAddress.getByName("224.0.0.1");
        int port = 5000;

        MulticastSocket socket = new MulticastSocket(port);
        InetAddress local = InetAddress.getLocalHost();
        NetworkInterface nif = NetworkInterface.getByInetAddress(local);
        socket.joinGroup(new InetSocketAddress(group, port), nif);

        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        
		System.out.println("Sniffer listening...");
        socket.receive(packet);
        System.out.println("From: " + packet.getAddress());
        System.out.println("Data: " + new String(packet.getData(), 0, packet.getLength()));

        socket.leaveGroup(new InetSocketAddress(group, port), nif);
        socket.close();
    }
}
