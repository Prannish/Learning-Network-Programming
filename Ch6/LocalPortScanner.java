import java.io.*;
import java.net.*;

public class LocalPortScanner{
	public static void main(String[] args){
		try{
			String host="google.com";
			Socket socket = new Socket(host,80);
			
			System.out.println("host : "+socket.getInetAddress());
			System.out.println("Host Port : "+socket.getPort());
			System.out.println("Localhost : "+socket.getLocalAddress());
			System.out.println("Local Port: "+socket.getLocalPort());
		
		}catch(UnknownHostException ex){
			System.out.println("Server not found");
		}
	}
}