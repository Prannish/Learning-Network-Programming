import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class GoogleIPv6Example {
    public static void main(String[] args) {
        try {
            // Get the IP addresses (both IPv4 and IPv6) associated with google.com
            InetAddress[] addresses = InetAddress.getAllByName("google.com");
            
            for (InetAddress address : addresses) {
                // Check if the address is an instance of Inet6Address (IPv6)
                if (address instanceof Inet6Address) {
                    Inet6Address ipv6Address = (Inet6Address) address;
                    
                    // Print the IPv6 address
                    System.out.println("IPv6 Address: " + ipv6Address.getHostAddress());
                    
                    // Get and print the hostname
                    String hostname = ipv6Address.getHostName();
                    System.out.println("Hostname: " + hostname);
                    
                    // Break after finding the first IPv6 address
                   // break;
                }
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }
}
