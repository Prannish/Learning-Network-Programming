import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.logging.*;
import java.nio.charset.StandardCharsets;

public class SingleFileHTTPServerDemo {
    private final byte[] content;
    private final byte[] header;
    private final int port = 9000;
    private final Logger logger=Logger.getLogger(SingleFileHTTPServerDemo.class.getName());

    public SingleFileHTTPServerDemo(byte[] data, String type) {
        this.content = data;
        if (type == null) type = "text/plain";

        String h = "HTTP/1.0 200 OK\r\n"
                + "Content-Length: " + data.length + "\r\n"
                + "Content-Type: " + type + "; charset=utf-8\r\n"
                + "\r\n";

        this.header = h.getBytes(StandardCharsets.US_ASCII);
    }

    public void start() throws Exception{
        try(ServerSocket server = new ServerSocket(port)){
            logger.log(Level.INFO,"Server Running at : http://localhost:" + port);

            while (true) {
                Socket s = server.accept();
                InputStream in = s.getInputStream();
                OutputStream out = s.getOutputStream();
        
                int c;
                while ((c = in.read()) != '\n' && c != -1);
        
                out.write(header);
                out.write(content);
                out.flush();
            }
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 1) return;

        Path file = Paths.get(args[0]);
        byte[] data = Files.readAllBytes(file);
        String type = URLConnection.getFileNameMap().getContentTypeFor(args[0]);

        new SingleFileHTTPServerDemo(data, type).start();
    }
}