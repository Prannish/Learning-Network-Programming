import java.net.*;
import java.io.*;
import java.util.Date;

public class MultithreadedDaytimeServer {
    public final static int PORT = 13;

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Multithreaded Daytime Server started on port " + PORT);
            while (true) {
                try {
                    Socket connection = server.accept();
                    Thread task = new DaytimeThread(connection);
                    task.start();
                } catch (IOException ex) {
                    System.err.println("Couldn't start thread");
                }
            }
        } catch (IOException ex) {
            System.err.println("Couldn't start server");
        }
    }
}

class DaytimeThread extends Thread {
    private Socket connection;

    public DaytimeThread(Socket connection) {
        this.connection = connection;
    }

    public void run() {
        try {
            Writer out = new OutputStreamWriter(connection.getOutputStream());
            Date now = new Date();
            out.write(now.toString() + "\r\n");
            out.flush();
            connection.close();
        } catch (IOException ex) {
            System.err.println("Connection error: " + ex);
        }
    }
}
