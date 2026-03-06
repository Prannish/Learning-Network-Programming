import java.io.*;
import java.net.*;
import java.util.*;

public class HeaderViewer {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java HeaderViewer <url1> <url2> ...");
            return;
        }

        for (int i = 0; i < args.length; i++) {
            try {
                URL u = new URL(args[i]);
                URLConnection uc = u.openConnection();

                System.out.println("URL: " + args[i]);
                System.out.println("Content-type: " + uc.getContentType());

                if (uc.getContentEncoding() != null) {
                    System.out.println("Content-encoding: " + uc.getContentEncoding());
                }
                if (uc.getDate() != 0) {
                    System.out.println("Date: " + new Date(uc.getDate()));
                }
                if (uc.getLastModified() != 0) {
                    System.out.println("Last modified: " + new Date(uc.getLastModified()));
                }
                if (uc.getExpiration() != 0) {
                    System.out.println("Expiration date: " + new Date(uc.getExpiration()));
                }
                if (uc.getContentLength() != -1) {
                    System.out.println("Content-length: " + uc.getContentLength());
                }

            } catch (MalformedURLException ex) {
                System.err.println(args[i] + " is not a valid URL");
            } catch (IOException ex) {
                System.err.println("Error reading URL: " + ex);
            }

            System.out.println();
        }
    }
}
