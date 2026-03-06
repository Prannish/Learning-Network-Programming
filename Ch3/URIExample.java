// URIExample.java

import java.net.*;

public class URIExample {
    public static void main(String[] args) throws Exception{
            // Example of a URI
            URI uri = new URI("https://www.example.com:80/docs/resource1.html?name=value#section");
            System.out.println("URI: " + uri);
            System.out.println("Scheme: " + uri.getScheme());
            System.out.println("Host: " + uri.getHost());
            System.out.println("Port: " + uri.getPort());
            System.out.println("Path: " + uri.getPath());
            System.out.println("Query: " + uri.getQuery());
            System.out.println("Fragment: " + uri.getFragment());

            // Convert URI to URL
            URL convertedURL = uri.toURL();
            System.out.println("Converted URL: " + convertedURL);
    }
}
