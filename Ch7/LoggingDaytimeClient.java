import java.io.*;
import java.net.Socket;

public class LoggingDaytimeClient {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 13;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Connected to server.");

            // Prompt user for username and password
            System.out.print("Enter username: ");
            String username = console.readLine();
            System.out.print("Enter password: ");
            String password = console.readLine();

            // Send username and password to server
            out.println(username);
            out.println(password);

            // Read and display server response
            String response = in.readLine();
            System.out.println("Server response: " + response);

        } catch (IOException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }
}
