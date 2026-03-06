import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class DictClient {

    public static final String SERVER = "dict.org";
    public static final int PORT = 2628;
    public static final int TIMEOUT = 15000;

    public static void main(String[] args) throws IOException {
        
        Socket socket = new Socket(SERVER, PORT);
        socket.setSoTimeout(TIMEOUT);

        OutputStream out = socket.getOutputStream();
        Writer writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
        InputStream in = socket.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));

        for (String word : args) {
            define(word, writer, reader);
        }

        writer.write("quit\r\n");
        writer.flush();
        
        // Explicitly close the socket now that error handling is simplified
        socket.close();
    }

    public static void define(String word, Writer writer, BufferedReader reader)
            throws IOException {

        writer.write("DEFINE eng-lat " + word + "\r\n");
        writer.flush();

        for (String line = reader.readLine(); line != null; line = reader.readLine()) {
            String trimmedLine = line.trim();

            if (trimmedLine.startsWith("250")) {
                return;
            } 
            else if (trimmedLine.startsWith("552")) { 
                System.out.println("No definition found for " + word);
                return;
            } 
            else if (trimmedLine.equals(".")) {
                return;
            }
            else if (trimmedLine.matches("^\\d{3} .*")) {
                continue;
            }
            else {
                System.out.println(line);
            }
        }
    }
}