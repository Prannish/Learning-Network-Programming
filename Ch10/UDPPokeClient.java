import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;

public class UDPPokeClient {

    public static void main(String[] args) {
        final String HOSTNAME = "localhost";
        final int PORT = 4445;
        final int TIMEOUT = 5000; // 5 seconds

        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress address = InetAddress.getByName(HOSTNAME);
            String message = "Ping";
            byte[] data = message.getBytes("UTF-8");

            DatagramPacket request = new DatagramPacket(data, data.length, address, PORT);
            socket.send(request);
            System.out.println("Sent packet to " + HOSTNAME + " on port " + PORT);

            socket.setSoTimeout(TIMEOUT);

            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String received = new String(response.getData(), 0, response.getLength(), "UTF-8");
            System.out.println("Received response: " + received);

            socket.close();
        } catch (SocketTimeoutException e) {
            System.err.println("Timeout reached: No response received.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
