import java.io.*;
import java.net.*;

public class DaytimeUDPClient {
    private final static int PORT = 13;
    private final static String HOSTNAME = "localhost"; 

    public static void main(String[] args) throws Exception,IOException {
        DatagramSocket socket = new DatagramSocket(0);
        socket.setSoTimeout(30000); 
        InetAddress host = InetAddress.getByName(HOSTNAME);

        DatagramPacket request = new DatagramPacket(new byte[1], 1, host, PORT);
        DatagramPacket response = new DatagramPacket(new byte[1024], 1024);

        socket.send(request);
        socket.receive(response);

        String result = new String(response.getData(), 0, response.getLength(), "US-ASCII");
        System.out.println(result);
        socket.close();
    }
}