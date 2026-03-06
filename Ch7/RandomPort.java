import java.io.*;
import java.net.*;

public class RandomPort{
	public static void main(String[] args) throws Exception{
		ServerSocket srv = new ServerSocket(0);   //here 0(zero) lets Server to choose free port
		System.out.println("This server runs IP : " + srv.getInetAddress() + " on port : " + srv.getLocalPort()); 
		//0.0.0.0-> its wild card addr to find localhost,wifi etc addr
		srv.close();
	}
}