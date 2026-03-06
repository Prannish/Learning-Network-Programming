import java.net.*;
import java.util.Date;
import java.io.*;

public class DaytimeUDPServer {
    private final static int PORT = 13;
    public static void main(String[] args) throws Exception,IOException {
        DatagramSocket socket = new DatagramSocket(PORT);
        System.out.println("Server running at port " + PORT);

        while (true) {
            DatagramPacket request = new DatagramPacket(new byte[1024], 1024);
            socket.receive(request);                   
            String daytime = new Date().toString();
            byte[] data = daytime.getBytes("US-ASCII");
            DatagramPacket response = new DatagramPacket(data, 
                data.length, request.getAddress(), request.getPort());
            socket.send(response);
            System.out.println(daytime + " " + request.getAddress());
        }
    }
}