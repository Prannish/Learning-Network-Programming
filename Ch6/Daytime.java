import java.net.*;
import java.text.*;
import java.util.Date;
import java.io.*;

public class Daytime {
    private static final String[] SERVERS = {
        "time-a-g.nist.gov", "time-b-g.nist.gov", "time-c-g.nist.gov",
        "time-d-g.nist.gov", "time-a-wwv.nist.gov", "time-b-wwv.nist.gov"
    };

    public static void main(String[] args) throws Exception {
        System.out.println("Network Time: " + getDateFromNetwork());
    }

    public static Date getDateFromNetwork() throws IOException, ParseException {
        Socket socket = new Socket(SERVERS[0], 13);
        socket.setSoTimeout(15000);
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(socket.getInputStream(), "US-ASCII"));
        String response = reader.readLine();
        socket.close();
        if (response == null || response.trim().isEmpty()) {
            throw new IOException("No response from server");
        }
        return parseDate(response);
    }

    static Date parseDate(String s) throws ParseException {
        String[] parts = s.trim().split("\\s+");
        if (parts.length < 3) throw new ParseException("Bad server response: " + s, 0);
        String datetime = parts[1] + " " + parts[2] + " UTC";
        SimpleDateFormat f = new SimpleDateFormat("yy-MM-dd HH:mm:ss z");
        return f.parse(datetime);
    }
}
