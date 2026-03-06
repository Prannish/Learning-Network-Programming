import java.net.*;
import java.util.Date;

public class UDPTimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(12345); // Port number
        byte[] buffer = new byte[256];
        System.out.println("UDP Time Server is running...");
        
        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
     
            String time = new Date().toString();
            byte[] timeBytes = time.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(timeBytes, timeBytes.length, packet.getAddress(), packet.getPort());
            socket.send(responsePacket);
        }
    }
}
