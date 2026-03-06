import java.io.IOException;
import java.net.*;
import java.util.logging.*;

public class LoggingServer {
    private static final Logger logger = Logger.getLogger(LoggingServer.class.getName());
    private static final int PORT = 12345;

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(PORT)) {
            logger.info("Server started on port " + PORT);
            while (true) {
                try {
                    Socket connection = server.accept();
                    handleClient(connection);
                } catch (IOException ex) {
                    logger.log(Level.SEVERE, "Error accepting connection: " + ex.getMessage(), ex);
                } catch (RuntimeException ex) {
                    logger.log(Level.SEVERE, "Unexpected error: " + ex.getMessage(), ex);
                }
            }
        } catch (IOException ex) {
            logger.log(Level.SEVERE, "Could not start server: " + ex.getMessage(), ex);
        }
    }

    private static void handleClient(Socket connection) {
        try {
            // For demonstration, just log a message and close the connection
            logger.info("Connected to client: " + connection.getRemoteSocketAddress());
        } catch (RuntimeException ex) {
            logger.log(Level.SEVERE, "Unexpected error: " + ex.getMessage(), ex);
        } finally {
            try {
                connection.close();
            } catch (IOException ex) {
                logger.log(Level.SEVERE, "Error closing connection: " + ex.getMessage(), ex);
            }
        }
    }
}
