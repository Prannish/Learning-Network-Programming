import java.net.*;

public class UDPTimeClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress serverAddress = InetAddress.getByName("localhost");
        int serverPort = 12345; // Port number used by the server

        // Send a request to the server
        byte[] request = new byte[0];
        DatagramPacket requestPacket = new DatagramPacket(request, request.length, serverAddress, serverPort);
        socket.send(requestPacket);

        // Receive the response from the server
        byte[] buffer = new byte[256];
        DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(responsePacket);
        
        String time = new String(responsePacket.getData(), 0, responsePacket.getLength());
        System.out.println("Current time from server: " + time);

        socket.close();
    }
}
