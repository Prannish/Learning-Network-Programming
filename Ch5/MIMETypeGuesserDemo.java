import java.net.*;
import java.io.*;

public class MIMETypeGuesserDemo {
    public static void main(String[] args) {
        // Example 1: guessContentTypeFromName based on file extensions
        System.out.println("Guessing from name:");
        System.out.println("example.jpg: " + URLConnection.guessContentTypeFromName("example.jpg"));
        System.out.println("document.pdf: " + URLConnection.guessContentTypeFromName("document.pdf"));
        System.out.println("song.mp3: " + URLConnection.guessContentTypeFromName("song.mp3"));
        System.out.println("text.txt: " + URLConnection.guessContentTypeFromName("text.txt"));
        System.out.println("data.xml: " + URLConnection.guessContentTypeFromName("data.xml"));
        System.out.println("style.css: " + URLConnection.guessContentTypeFromName("style.css"));

        // Example 2: guessContentTypeFromStream based on initial bytes
        System.out.println("\nGuessing from stream:");
        try {
            // HTML stream (starts with <html>)
            ByteArrayInputStream htmlStream = new ByteArrayInputStream("<html><body>Hello</body></html>".getBytes());
            System.out.println("HTML stream: " + URLConnection.guessContentTypeFromStream(htmlStream));

            // XML stream (starts with <?xml)
            ByteArrayInputStream xmlStream = new ByteArrayInputStream("<?xml version=\"1.0\"?><root></root>".getBytes());
            System.out.println("XML stream: " + URLConnection.guessContentTypeFromStream(xmlStream));

            // Plain text stream
            ByteArrayInputStream textStream = new ByteArrayInputStream("This is plain text.".getBytes());
            System.out.println("Text stream: " + URLConnection.guessContentTypeFromStream(textStream));

            // Note: For binary like JPG or PDF, it might not guess accurately without actual headers
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
