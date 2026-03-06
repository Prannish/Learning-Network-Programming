import java.net.*;
import java.io.*;

public class DaytimeClient {

    public static void main(String[] args) {

        // Default server if no argument is given
        String hostname = args.length > 0 ? args[0] : "time.nist.gov";

        try (Socket socket = new Socket(hostname, 13)) {

            socket.setSoTimeout(15000);   // 15 seconds timeout

            InputStream in = socket.getInputStream();
            InputStreamReader reader = new InputStreamReader(in, "ASCII");
            StringBuilder time = new StringBuilder();

            for (int c = reader.read(); c != -1; c = reader.read()) {
                time.append((char) c);
            }

            System.out.println("Time from " + hostname + ":");
            System.out.println(time);

        } catch (IOException ex) {
            System.err.println("Error: Could not connect to " + hostname);
            System.err.println(ex);
        }
    }
}
