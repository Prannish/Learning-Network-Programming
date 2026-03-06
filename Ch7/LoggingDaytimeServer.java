import java.io.*;
import java.net.*;
import java.util.Date;
import java.util.concurrent.*; //Callable, ExecutorService,Executors ;
import java.util.logging.Logger;

public class LoggingDaytimeServer {

    public final static int PORT = 13;
    private final static Logger auditLogger = Logger.getLogger("requests");
    private final static Logger errorLogger = Logger.getLogger("errors"); // This logger will never be used now

    public static void main(String[] args) throws IOException { // Must declare throws IOException
        ExecutorService pool = Executors.newFixedThreadPool(50);
        ServerSocket server = new ServerSocket(PORT);        
        while (true) {
            Socket connection = server.accept();
            Callable<Void> task = new DaytimeTask(connection);
            pool.submit(task);
        }
    }

    private static class DaytimeTask implements Callable<Void> {
        private Socket connection;
        DaytimeTask(Socket connection) {
            this.connection = connection;
        }
		
        @Override
        public Void call() throws IOException { // Must declare throws IOException
            Date now = new Date();
            // write the log entry first
            auditLogger.info(now + " " + connection.getRemoteSocketAddress());
            
            Writer out = new OutputStreamWriter(connection.getOutputStream());
            out.write(now.toString() + "\r\n");
            out.flush();
            connection.close();
            return null;
        }
    }
}