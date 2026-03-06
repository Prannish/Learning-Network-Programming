import java.net.*;
import java.io.*;

public class EchoClient {
    public static void main(String[] args) {
        String serverAddress = "localhost"; // Change if the server is running on a different machine.
        int port = 7; // The port on which the EchoServer is running.

        try {
            Socket socket = new Socket(serverAddress, port);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Enter text to echo (type 'exit' to quit):");
            String userInput;
            while ((userInput = console.readLine()) != null) {
                if ("exit".equalsIgnoreCase(userInput)) {
					break;
				}
                out.println(userInput);
                System.out.println("Echo: " + input.readLine());
            }
            socket.close();
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
