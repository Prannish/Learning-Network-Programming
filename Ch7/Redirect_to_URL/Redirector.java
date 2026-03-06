import java.io.*;
import java.net.*;
import java.util.*;
import java.util.logging.*;

public class Redirector {

    private static final Logger logger = Logger.getLogger(Redirector.class.getName());
    private final String newSite="https://www.google.com";
    private final int port=8080;

    public void start() {
        try (ServerSocket server = new ServerSocket(port)) {
            logger.info("Redirector running on port " + port + " shifting to " + newSite);
            while (true) {
                try {
                    Socket s = server.accept();
                    Thread t = new RedirectThread(s);
                    t.start();
                } catch (IOException ex) {
                    logger.warning("Exception accepting connection");
                }
            }
        } catch (IOException ex) {
            logger.log(Level.SEVERE, "Could not start server", ex);
        }
    }

    private class RedirectThread extends Thread {
        private final Socket connection;

        RedirectThread(Socket s) {
            this.connection = s;
        }

        public void run() {
            try {
                Writer out = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream(), "US-ASCII"));
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));

                // Read the first line (Request Line)
                String get = in.readLine();
                if (get == null) return;

                // FIX: Changed split regex to whitespace to correctly capture the file path
                String[] pieces = get.split("\\s+");
                if (pieces.length < 2) return; 
                String theFile = pieces[1];

                if (get.contains("HTTP")) {
                    out.write("HTTP/1.0 302 FOUND\r\n");
                    out.write("Date: " + new Date() + "\r\n");
                    out.write("Server: Redirector 1.1\r\n");
                    out.write("Location: " + newSite + theFile + "\r\n");
                    out.write("Content-type: text/html\r\n\r\n");
                    out.flush();
                }

                out.write("<HTML><HEAD><TITLE>Document moved</TITLE></HEAD>\r\n");
                out.write("<BODY><H1>Document moved</H1>\r\n");
                out.write("The document " + theFile
                    + " has moved to\r\n<A HREF=\"" + newSite + theFile + "\">"
                    + newSite + theFile
                    + "</A>.\r\n Please update your bookmarks<P>");
                out.write("</BODY></HTML>\r\n");
                out.flush();
                
                logger.info("Redirected " + connection.getRemoteSocketAddress());
            } catch (IOException ex) {
                logger.log(Level.WARNING, "Error talking to " + connection.getRemoteSocketAddress(), ex.getCause());
            } finally {
                try {
                    connection.close();
                } catch (Exception e) {
                }
            }
        }
    }

    public static void main(String[] args) {
        // Example: Redirect all local traffic to Google
        new Redirector().start();
    }
}

/*
	run-> java Redirector;
	Open your browser and type http://localhost:8080 to redirect google.com
*/