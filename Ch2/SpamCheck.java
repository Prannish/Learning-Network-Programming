import java.net.InetAddress;
import java.net.UnknownHostException;

public class SpamCheck {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("Usage: java SpamCheck <IP address>");
            System.exit(1);
        }

        String ipAddress = args[0];
        if (isListedInSBL(ipAddress)) {
            System.out.println(ipAddress + " is listed in the Spamhaus Block List.");
        } else {
            System.out.println(ipAddress + " is not listed in the Spamhaus Block List.");
        }
    }

    public static boolean isListedInSBL(String ipAddress) throws Exception {
        String[] parts = ipAddress.split("\\.");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid IP address format");
        }

        // Reverse the IP address
        String reversedIp = parts[3] + "." + parts[2] + "." + parts[1] + "." + parts[0];

        // Construct the query domain
        String query = reversedIp + ".sbl.spamhaus.org";

        try {
            InetAddress.getByName(query);
            // If the query does not throw an UnknownHostException, the IP is listed
            return true;
        } catch (UnknownHostException e) {
            // If an UnknownHostException is thrown, the IP is not listed
            return false;
        }
    }
}
