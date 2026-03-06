//Inet6Add.java
import java.net.Inet6Address;
import java.net.*;

public class Inet6Add {
    public static void main(String[] args) throws Exception{
            // Create an IPv6 address from a string
            String ipString = "2404:6800:4002:82c::200e";
            Inet6Address ipv6Address = (Inet6Address) InetAddress.getByName(ipString);
			
			 // Get the host name from the IPv6 address
            String hostname = ipv6Address.getHostName();
            System.out.println("Hostname: " + hostname);
            
            // Print the IPv6 address
			System.out.println("IPv6 Address: " + ipv6Address.getHostName());
            System.out.println("IPv6 Address: " + ipv6Address.getHostAddress());
			
            // Check if the address is a loopback address
            System.out.println("Is Loopback: " + ipv6Address.isLoopbackAddress());
            
    }
}