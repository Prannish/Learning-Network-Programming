//NetInterfaceByName.java
import java.net.*;

public class NetInterfaceByName{
	public static void main(String[] args) throws Exception{
		InetAddress local = InetAddress.getByName("localhost");
		NetworkInterface ni = NetworkInterface.getByInetAddress(local);
		System.out.println("Network Interface Details : \n " + ni);
	}
}