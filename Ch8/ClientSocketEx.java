//ServerSocketEx.java
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

public class ClientSocketEx{
	public static void main( String[] args) throws Exception{
		SSLSocketFactory factory = (SSLSocketFactory)SSLSocketFactory.getDefault();
		Socket socket = factory.createSocket("localhost",1422);
		System.out.println("Client Connected\n" + socket);
		socket.close();
	}
}