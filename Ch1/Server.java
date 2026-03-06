//Server.java
import java.io.*;
import java.net.*;
public class Server{
	public static void main(String[] args) throws Exception{
		ServerSocket ss = new ServerSocket(9000);

		Socket s= ss.accept();
		DataInputStream dis = new DataInputStream(s.getInputStream());
		String str = (String)dis.readUTF();
		System.out.println("Client Message : " + str);
		dis.close();
		s.close();
		ss.close();
	}
}
