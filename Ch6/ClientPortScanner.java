import java.io.IOException;
import java.net.Socket;
import java.net.InetSocketAddress;

class ClientPortScanner {
    public static void main(String[] args) {
        String host = "localhost";
        int startPort = 1;
        int endPort = 100;   //65536
        int timeout = 2000;

        System.out.println("Starting scan on " + host);

        for (int port = startPort; port <= endPort; port++) {
            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(host, port), timeout);
                System.out.println("Port " + port + " is open");
            } catch (IOException e) {
                System.out.println("Port is closed or unreachable.");
				
            }
        }
    }
}