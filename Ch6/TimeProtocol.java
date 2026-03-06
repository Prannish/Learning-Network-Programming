import java.net.*;
import java.io.*;
import java.util.Date;

public class TimeProtocol {	//finds today date and time

    private static final String HOSTNAME = "time.nist.gov";

    // Seconds between 1900-01-01 and 1970-01-01
    private static final long differenceBetweenEpochs = 2208988800L;

    public static void main(String[] args) throws Exception {
        Date d = getDateFromNetwork();
        System.out.println("It is " + d);
    }

    public static Date getDateFromNetwork() throws IOException {

        // Create socket
        Socket socket = new Socket(HOSTNAME, 37);
        socket.setSoTimeout(15000);

        InputStream raw = socket.getInputStream();

        long secondsSince1900 = 0;

        // Read 4 bytes (big-endian)
        for (int i = 0; i < 4; i++) {
            int b = raw.read();
            if (b == -1) {
                socket.close();
                throw new IOException("Unexpected end of stream");
            }
            secondsSince1900 = (secondsSince1900 << 8) | (b & 0xFF);
        }

        socket.close();

        long secondsSince1970 = secondsSince1900 - differenceBetweenEpochs;
        long msSince1970 = secondsSince1970 * 1000;

        return new Date(msSince1970);
    }
}