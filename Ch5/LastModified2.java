import java.io.*;
import java.net.*;
import java.util.*;

public class LastModified2 {
    public static void main(String[] args) throws MalformedURLException, IOException {
        for (String arg : args) {
            URL url = new URL(arg);
            HttpURLConnection http = (HttpURLConnection) url.openConnection();
            http.setRequestMethod("HEAD");

            int responseCode = http.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                long lastModified = http.getLastModified();
                if (lastModified > 0) {
                    System.out.println(url + " was last modified at " + new Date(lastModified));
                } else {
                    System.out.println(url + " does not provide a Last-Modified header.");
                }
            } else {
                System.out.println(url + " returned HTTP response code " + responseCode);
            }
        }
    }
}
