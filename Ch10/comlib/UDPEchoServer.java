import java.net.*;

public class UDPEchoServer extends UDPServer {
    public final static int DEFAULT_PORT = 7; // Default echo port

    public UDPEchoServer() {
        super(DEFAULT_PORT);
    }

    public static void main(String[] args) {
        UDPServer server = new UDPEchoServer();
        Thread t = new Thread(server);
        t.start();
    }

    @Override
    public void response(DatagramSocket socket, DatagramPacket request) {
        try {
            // Get the data from the received packet
            byte[] data = request.getData();
            int length = request.getLength();
            InetAddress address = request.getAddress();
            int port = request.getPort();

            // Create a new packet with the same data to send back to the client
            DatagramPacket responsePacket = new DatagramPacket(data, length, address, port);
            socket.send(responsePacket);
        } catch (Exception e) {
            System.err.println("Error while responding to packet");
            e.printStackTrace();
        }
    }
}
