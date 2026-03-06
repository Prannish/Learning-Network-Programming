import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.io.IOException;

public class ServerPerformance {
    public static void setPerformancePreferences(int connectionTime, int latency, int bandwidth) {
        System.out.println("\n--- Performance Preferences Set ---");
        System.out.println("Connection Time Preference: " + connectionTime);
        System.out.println("Latency Preference: " + latency);
        System.out.println("Bandwidth Preference: " + bandwidth);
        System.out.println("---------------------------------");
    }

    public static void printSoTimeout(ServerSocket server) throws IOException {
        int timeout = 0;
        timeout = server.getSoTimeout();

        if (timeout > 0) {
            System.out.println(server + " will time out after " + timeout + " milliseconds.");
        } else if (timeout == 0) {
            System.out.println(server + " will never time out.");
        } else {
            System.out.println("Impossible condition occurred in " + server + ": Timeout cannot be less than zero.");
        }
    }

    public static void main(String[] args) throws IOException, SocketTimeoutException {
        int port = 8080;
        int timeoutMillis = 30000;
        setPerformancePreferences(1, 2, 0);
        ServerSocket server = null;
        server = new ServerSocket(port);
        server.setSoTimeout(timeoutMillis);
        printSoTimeout(server);
        System.out.println("\nServer listening on port " + port + ". Waiting for a connection...");

        Socket s = server.accept(); 
        System.out.println("Connection accepted from: " + s.getInetAddress());
        s.close();
        
        server.close(); 
    }
}