//WAP to read the headers and contents from google.com securely(using SSLServerSocket).
import java.io.*;
import javax.net.ssl.*;

public class HTTPSClient {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java HTTPSClient host");
            return;
        }
        int port = 443; // default https port
        String host = args[0];
        SSLSocketFactory factory = (SSLSocketFactory) SSLSocketFactory.getDefault();
        SSLSocket socket = null;

        try {
            socket = (SSLSocket) factory.createSocket(host, port);

            // enable all the suites
            String[] supported = socket.getSupportedCipherSuites();
            socket.setEnabledCipherSuites(supported);

            Writer out = new OutputStreamWriter(socket.getOutputStream(), "UTF-8");
            out.write("GET http://" + host + "/ HTTP/1.1\r\n");
            out.write("Host: " + host + "\r\n");
            out.write("\r\n");
            out.flush();

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // read the header
            String s;
            while ((s = in.readLine()) != null && !s.equals("")) {
                System.out.println(s);
            }
            System.out.println();

            // read the length
            String contentLength = in.readLine();
            int length = Integer.MAX_VALUE;
            
            try {
                if (contentLength != null) {
                    length = Integer.parseInt(contentLength.trim(), 16);
                }
            } catch (NumberFormatException ex) {

            }
            System.out.println(contentLength);

            int c;
            int i = 0;
            while ((c = in.read()) != -1 && i++ < length) {
                System.out.write(c);
            }

            System.out.println();
            
        } catch (IOException ex) {
            System.err.println(ex);
        } finally {
            try {
                if (socket != null) socket.close();
            } catch (IOException e) {}
        }
    }
}

/*	Run->	java HTTPSClient google.com
*/