import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        int port = 9000;
        try (DatagramSocket socket = new DatagramSocket(port)) {
            System.out.println("Server is listening on port " + port);
            ReceiverThread receiver = new ReceiverThread(socket);
            receiver.start();

            receiver.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}