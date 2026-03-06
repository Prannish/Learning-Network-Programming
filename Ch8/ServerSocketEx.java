//ServerSocketEx.java
import java.net.*;
import javax.net.ssl.SSLServerSocketFactory;

public class ServerSocketEx{
	public static void main( String[] args) throws Exception{
		SSLServerSocketFactory factory = (SSLServerSocketFactory)SSLServerSocketFactory.getDefault();  //Secure socket Algorithm(SHA-256)
		ServerSocket ss = factory.createServerSocket(1422);
		Socket s = ss.accept();
		System.out.println("Client Securely Connected");
		s.close();
	}
}