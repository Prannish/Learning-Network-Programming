import java.net.*;
import java.io.*;
import java.util.Date;
import java.util.concurrent.*;

public class PooledDaytimeServer {
    public final static int PORT = 13;
    public static void main(String[] args) throws IOException {
        ExecutorService pool = Executors.newFixedThreadPool(50);   //Creates a thread pool with a fixed size of 50.
        ServerSocket server = new ServerSocket(PORT);
        while (true) {
            Socket connection = server.accept();
            
            Callable<Void> task = new DaytimeTask(connection); // Prepares client connection submitable task for thread pool.
            pool.submit(task);
        }
    }

    private static class DaytimeTask implements Callable<Void> {
        private Socket connection;
        DaytimeTask(Socket connection) {
            this.connection = connection;
        }

        @Override
        public Void call() throws IOException {
            Writer out = new OutputStreamWriter(connection.getOutputStream());
            Date now = new Date();
            out.write(now.toString() + "\r\n");
            out.flush();
            connection.close();
            return null;
        }
    }
}