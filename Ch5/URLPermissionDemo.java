import java.net.*;
import java.security.Permission;
import java.io.IOException;

public class URLPermissionDemo {
    public static void main(String[] args) {
        try {
            // Using a site that typically allows connections by default (no security manager)
            URL url = new URL("https://www.w3schools.com");
            URLConnection conn = url.openConnection();
            Permission perm = conn.getPermission();
            if (perm != null) {
                System.out.println("Permission needed: " + perm);
            } else {
                System.out.println("No permission needed (default behavior)");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
