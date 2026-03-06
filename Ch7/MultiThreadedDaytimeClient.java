import java.net.*;
import java.io.*;

class MultiThreadedDaytimeClient {
    public static void main(String[] args) {
        String serverAddress = "localhost"; // Change if the server is running on a different machine.
        int port = 13; // The port on which the DaytimeServer is running.

        try {
            Socket socket = new Socket(serverAddress, port);
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String serverResponse = input.readLine();
            System.out.println("Server Date and Time: " + serverResponse);
            socket.close();
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
