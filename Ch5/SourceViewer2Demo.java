import java.io.*;
import java.net.*;

public class SourceViewer2Demo {
  public static void main(String[] args) throws IOException {
    if (args.length > 0) {
      // Open the URLConnection for reading
      URL url = new URL(args[0]);
      URLConnection connection = url.openConnection();

      // Specify character encoding (optional but recommended)
      String charset = connection.getContentType();
      if (charset != null && charset.indexOf("charset=") != -1) {
        charset = charset.substring(charset.indexOf("charset=") + 8);
      } else {
        // Use a default encoding if not provided (e.g., UTF-8)
        charset = "UTF-8";
      }

      try (InputStream raw = connection.getInputStream();
           InputStream buffer = new BufferedInputStream(raw);
           Reader reader = new InputStreamReader(buffer, charset)) {
			int c;
			while ((c = reader.read()) != -1) {
			  System.out.print((char) c);
			}
        }
    } else {
      System.err.println("Usage: java SourceViewer2Demo <URL>");
    }
  }
}
