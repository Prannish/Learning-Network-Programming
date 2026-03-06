import java.net.*;

public class MulticastSender {
    public static void main(String[] args) throws Exception {
        InetAddress group = InetAddress.getByName("224.0.0.1");
        int port = 5000;

        MulticastSocket socket = new MulticastSocket();
        InetAddress local = InetAddress.getLocalHost();
        NetworkInterface nif = NetworkInterface.getByInetAddress(local);
        
		socket.setNetworkInterface(nif);
        socket.setTimeToLive(1);
        socket.setLoopbackMode(true);

        String msg = "Hello Multicast World";
        DatagramPacket packet = new DatagramPacket(msg.getBytes(), msg.length(), group, port);
        socket.send(packet);
        System.out.println("Multicast message sent");

        socket.close();
    }
}
