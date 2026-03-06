//CookiePolicyDemo.java
import java.net.*;
public class CookiePolicyDemo {

    public static void main(String[] args) {
        try {
            // Default CookieManager with ACCEPT_ORIGINAL_SERVER policy
            CookieManager defaultManager = new CookieManager();
            defaultManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
            CookieHandler.setDefault(defaultManager);

            // Test cookies
            HttpCookie govCookie = new HttpCookie("test", "value");
            govCookie.setDomain("example.gov");

            HttpCookie comCookie = new HttpCookie("test", "value");
            comCookie.setDomain("example.com");

            // Test URIs
            URI govUri = new URI("http://example.gov");
            URI comUri = new URI("http://example.com");

            // Add cookies to the default manager
            defaultManager.getCookieStore().add(govUri, govCookie);
            defaultManager.getCookieStore().add(comUri, comCookie);

            // Print results for default manager
            System.out.println("Default Policy (ACCEPT_ORIGINAL_SERVER) - Cookies for " + govUri + ": " + defaultManager.getCookieStore().get(govUri));
            System.out.println("Default Policy (ACCEPT_ORIGINAL_SERVER) - Cookies for " + comUri + ": " + defaultManager.getCookieStore().get(comUri));

            // Custom CookiePolicy
            CookieManager customManager = new CookieManager();
            customManager.setCookiePolicy(new NoGovernmentCookies());
            CookieHandler.setDefault(customManager);

            // Add cookies to the custom manager
            customManager.getCookieStore().add(govUri, govCookie);
            customManager.getCookieStore().add(comUri, comCookie);

            // Print results for custom manager
            System.out.println("Custom Policy (NoGovernmentCookies) - Cookies for " + govUri + ": " + customManager.getCookieStore().get(govUri));
            System.out.println("Custom Policy (NoGovernmentCookies) - Cookies for " + comUri + ": " + customManager.getCookieStore().get(comUri));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static class NoGovernmentCookies implements CookiePolicy {
        @Override
        public boolean shouldAccept(URI uri, HttpCookie cookie) {
            return !(uri.getAuthority().toLowerCase().endsWith(".gov") || 
                     cookie.getDomain().toLowerCase().endsWith(".gov"));
        }
    }
}
