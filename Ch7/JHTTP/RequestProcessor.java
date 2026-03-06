import java.io.*;
import java.net.*;
import java.util.*;
import java.util.logging.*;

public class RequestProcessor implements Runnable {
    private final static Logger logger = Logger.getLogger(RequestProcessor.class.getCanonicalName());
    private File rootDirectory;
    private String indexFile;
    private Socket connection;

    public RequestProcessor(File rootDirectory, String indexFile, Socket connection) {
        if (rootDirectory.isFile()) {
            throw new IllegalArgumentException("rootDirectory must be a directory, not a file");
        }
        this.rootDirectory = rootDirectory;
        this.indexFile = indexFile;
        this.connection = connection;
    }

    @Override
    public void run() {
        try {
            OutputStream raw = new BufferedOutputStream(connection.getOutputStream());
            Writer out = new OutputStreamWriter(raw);
            Reader in = new InputStreamReader(new BufferedInputStream(connection.getInputStream()), "US-ASCII");
            
            StringBuilder requestLine = new StringBuilder();
            while (true) {
                int c = in.read();
                if (c == '\r' || c == '\n' || c == -1) break;
                requestLine.append((char) c);
            }

            String get = requestLine.toString();
            logger.info(connection.getRemoteSocketAddress() + " " + get);
            
            // Basic response logic
            String[] tokens = get.split("\\s+");
            if (tokens.length >= 2 && tokens[0].equals("GET")) {
                String fileName = tokens[1];
                if (fileName.endsWith("/")) fileName += indexFile;
                
                // For a real server, you would read the file from rootDirectory here
                out.write("HTTP/1.0 200 OK\r\n");
                out.write("Content-type: text/html\r\n\r\n");
                out.write("<html><body><h1>File Requested: " + fileName + "</h1></body></html>");
                out.flush();
            }
        } catch (IOException ex) {
            logger.log(Level.WARNING, "Error talking to " + connection.getRemoteSocketAddress(), ex);
        } finally {
            try {
                connection.close();
            } catch (IOException ex) {}
        }
    }
}