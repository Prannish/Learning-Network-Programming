import java.net.*;
import java.io.*;
import java.util.*;

public class BlockTrackingCookies {

    // Custom Policy: block known tracking cookies
    static class NoTrackingPolicy implements CookiePolicy {

        // Common tracking cookie names (real world)
        private static final List<String> blocked = Arrays.asList(
            "_ga", "_gid", "_gat",      // Google Analytics
            "__gads", "__gpi"          // Google Ads
        );

        @Override
        public boolean shouldAccept(URI uri, HttpCookie cookie) {
            String name = cookie.getName().toLowerCase();

            // If cookie name matches any tracking cookie → reject
            for (String bad : blocked) {
                if (name.contains(bad)) {
                    System.out.println("Blocked tracking cookie: " + cookie);
                    return false;
                }
            }

            // Otherwise accept
            System.out.println("Accepted cookie: " + cookie);
            return true;
        }
    }

    public static void main(String[] args) throws Exception {

        // Use our custom blocking policy
        CookieManager cm = new CookieManager(null, new NoTrackingPolicy());
        CookieHandler.setDefault(cm);

        // Visit a site that sets cookies
        URL url = new URL("https://www.httpbin.org/cookies/set?session=abc123");
        url.openConnection().getInputStream().close();

        // Show all accepted cookies
        System.out.println("\nFinal Accepted Cookies:");
        for (HttpCookie c : cm.getCookieStore().getCookies()) {
            System.out.println(c);
        }
    }
}
