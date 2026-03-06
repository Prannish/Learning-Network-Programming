import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPPokeServer {

    public static void main(String[] args) {
        final int PORT = 4445;

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Poke Server is running...");

            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                InetAddress clientAddress = request.getAddress();
                int clientPort = request.getPort();
                String responseMessage = "Pong";
                byte[] responseData = responseMessage.getBytes("UTF-8");
                DatagramPacket response = new DatagramPacket(responseData, responseData.length, clientAddress, clientPort);
                socket.send(response);

                System.out.println("Received packet from " + clientAddress + ":" + clientPort + " and sent response");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
