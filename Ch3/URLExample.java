// URLExample.java
import java.net.*;

public class URLExample {
    public static void main(String[] args)  throws Exception{
            URL url = new URL("https://www.example.com/docs/resource1.html?name=value#section");
			
            System.out.println("URL: " + url);
            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Host: " + url.getHost());
            System.out.println("Port: " + url.getDefaultPort());
            System.out.println("Path: " + url.getPath());
			System.out.println("File: " + url.getFile());
            System.out.println("Query: " + url.getQuery());
            System.out.println("Fragment: " + url.getRef());
            
            // Convert URL to URI
            URI convertedURI = url.toURI();
            System.out.println("Converted URI: " + convertedURI);
        } 
}
