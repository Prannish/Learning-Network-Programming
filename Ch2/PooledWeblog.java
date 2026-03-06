//PooledWeblog.java
import java.net.*;
import java.util.concurrent.*;
import java.util.*;
import java.io.*;

class LookupTask implements Callable<String> {
    private String line;

    public LookupTask(String line) {
        this.line = line;
    }

    @Override
    public String call() throws Exception {
        try {
            // Separate IP
            int index = line.indexOf(' ');
            String address = line.substring(0, index);
            String theRest = line.substring(index);
            String hostname = InetAddress.getByName(address).getHostName();
            return hostname + " " + theRest;
        } catch (Exception ex) {
            return line;
        }
    }
}

class LogEntry {
    String original;
    Future<String> future;

    LogEntry(String original, Future<String> future) {
        this.original = original;
        this.future = future;
    }
}

class PooledWeblog {
    private final static int NUM_THREADS = 4;

    public static void main(String[] args) throws IOException {
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        Queue<LogEntry> results = new LinkedList<LogEntry>();

        try (BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(args[0]), "UTF-8"))) {
            for (String entry = in.readLine(); entry != null; entry = in.readLine()) {
                LookupTask task = new LookupTask(entry);
                Future<String> future = executor.submit(task); // 1. Callback per entry
                LogEntry result = new LogEntry(entry, future);
                results.add(result); // 2. Add callback to queue
            }

            // Start printing the results. This blocks each time a result isn't ready
            for (LogEntry result : results) {
                try {
                    System.out.println(result.future.get());
                } catch (InterruptedException | ExecutionException ex) {
                    System.out.println(result.original);
                }
            }
        } finally {
            executor.shutdown();
        }
    }
}

//run wifi_203.txt as arg along with java PooledWeblog wifi_203.txt