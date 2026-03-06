import java.net.Socket;
import java.io.IOException;

public class ClientPerformance {
    public static void main(String[] args) throws IOException {
        
        String serverAddress = "127.0.0.1"; //localhost
        int port = 8080; 

        System.out.println("Attempting to connect to server at " + serverAddress + ":" + port + "...");
        Socket clientSocket = new Socket(serverAddress, port);
        
        System.out.println("Connection successful!");
        System.out.println("Client local port: " + clientSocket.getLocalPort());

        clientSocket.close();
        System.out.println("Client socket closed.");
    }
}