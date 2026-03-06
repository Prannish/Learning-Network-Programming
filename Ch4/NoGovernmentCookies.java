import java.net.*;

public class NoGovernmentCookies implements CookiePolicy {

    @Override
    public boolean shouldAccept(URI uri, HttpCookie cookie) {
        return !(uri.getAuthority().toLowerCase().endsWith(".org") || 
                 cookie.getDomain().toLowerCase().endsWith(".gov"));
    }

    public static void main(String[] args) throws Exception{
            // Set the custom cookie policy
            CookieManager manager = new CookieManager(null, new NoGovernmentCookies());
            CookieHandler.setDefault(manager);

            // Test cookies
            HttpCookie govCookie = new HttpCookie("test", "value");
            govCookie.setDomain("example.gov");

            HttpCookie comCookie = new HttpCookie("test", "value");
            comCookie.setDomain("example.com");

            // Test URIs
            URI govUri = new URI("http://example.gov");
            URI comUri = new URI("http://example.com");

            // Add cookies and print results
            manager.getCookieStore().add(govUri, govCookie);
            manager.getCookieStore().add(comUri, comCookie);

            System.out.println("Cookies for " + govUri + ": " + manager.getCookieStore().get(govUri));
            System.out.println("Cookies for " + comUri + ": " + manager.getCookieStore().get(comUri));
    }
}
