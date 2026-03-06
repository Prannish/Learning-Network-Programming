////You should run FastUDPDiscardServer, which contains the main method, not UDPServer
import java.net.*;

public class UDPEchoClient {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket();
            InetAddress address = InetAddress.getByName("localhost");
            int port = 7; // Must match the server port

            // Prepare and send the request packet
            String message = "Hello, UDP server!";
            byte[] buffer = message.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);
            socket.send(packet);

            // Prepare to receive the response
            packet = new DatagramPacket(new byte[buffer.length], buffer.length);
            socket.receive(packet);
            String response = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Received response: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}
