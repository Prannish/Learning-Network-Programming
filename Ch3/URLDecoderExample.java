//URLDecoderExample.java
import java.io.*;
import java.net.*;

public class URLDecoderExample {
    public static void main(String[] args) {
        try {
            String input = "https://www.google.com/search?hl=en&as_q=Java&as_epq=I%2FO";
            String encoded = URLEncoder.encode(input, "UTF-8");
            System.out.println("Encoded URL: " + encoded);
            String decoded = URLDecoder.decode(encoded, "UTF-8");
            System.out.println("Decoded URL: " + decoded);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}
