import java.net.InetAddress;
import java.net.UnknownHostException;

public class GoogleIPAndHostname {
    public static void main(String[] args) {
        try {
            // Get the InetAddress object for google.com
            InetAddress googleInetAddress = InetAddress.getByName("google.com");

            System.out.println("IP Address of google.com: " + googleInetAddress);

            // Retrieve and print the IP address
            String ipAddress = googleInetAddress.getHostAddress();
            System.out.println("IP Address of google.com: " + ipAddress);

            // Retrieve and print the hostname
            String hostName = googleInetAddress.getHostName();
            System.out.println("Hostname of google.com: " + hostName);

        } catch (UnknownHostException e) {
            System.err.println("Unable to resolve host: " + e.getMessage());
        }
    }
}
