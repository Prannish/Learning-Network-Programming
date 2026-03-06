import java.net.*;
public class UDPClient {
    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 9000;
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName(hostname);
            SenderThread sender = new SenderThread(socket, address, port);
            ReceiverThread receiver = new ReceiverThread(socket);

            sender.start();
            receiver.start();

            sender.join();
            receiver.halt(); 
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}