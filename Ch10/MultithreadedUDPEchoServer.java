import java.net.*;

public class MultithreadedUDPEchoServer {
    public static final int PORT = 7; // Default port
    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Server is listening on port " + PORT);
            while (true) {
                DatagramPacket requestPacket = new DatagramPacket(new byte[1024], 1024);
                socket.receive(requestPacket);
                // Create a new thread to handle the received packet
                new Thread(new ClientHandler(socket, requestPacket)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private DatagramSocket socket;
    private DatagramPacket requestPacket;

    public ClientHandler(DatagramSocket socket, DatagramPacket requestPacket) {
        this.socket = socket;
        this.requestPacket = requestPacket;
    }

    @Override
    public void run() {
        try {
            byte[] data = requestPacket.getData();
            int length = requestPacket.getLength();
            InetAddress address = requestPacket.getAddress();
            int port = requestPacket.getPort();

            // Echo the packet back to the client
            DatagramPacket responsePacket = new DatagramPacket(data, length, address, port);
            socket.send(responsePacket);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
