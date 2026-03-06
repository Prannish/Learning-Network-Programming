//Client.java
import java.io.*;
import java.net.*;
public class Client{
	public static void main(String[] args) throws Exception{
		Socket s = new Socket("localhost",9000);
		DataOutputStream dos = new DataOutputStream(s.getOutputStream());
		dos.writeUTF("Hello Server");
		dos.writeUTF("Client 1: ");
		
		dos.flush();
		dos.close();
		s.close();
	}
}
