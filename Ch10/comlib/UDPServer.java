//You should run FastUDPDiscardServer, which contains the main method, not UDPServer
import java.net.*;

public abstract class UDPServer implements Runnable {
    private DatagramSocket socket;
    private int port;

    public UDPServer(int port) {
        this.port = port;
        try {
            this.socket = new DatagramSocket(port);
        } catch (SocketException e) {
            System.err.println("Failed to create DatagramSocket on port " + port);
            e.printStackTrace();
            System.exit(1);
        }
    }

    @Override
    public void run() {
        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        while (true) {
            try {
                socket.receive(packet);
                response(socket, packet);
            } catch (Exception e) {
                System.err.println("Error while receiving or processing packet");
                e.printStackTrace();
            }
        }
    }

    public abstract void response(DatagramSocket socket, DatagramPacket request);
}
