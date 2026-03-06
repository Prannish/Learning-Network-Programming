//NetInterfaceByAddress.java
import java.net.*;

public class NetInterfaceByAddress{
	public static void main(String[] args) throws Exception{
		InetAddress local = InetAddress.getByName("127.0.0.1");
		NetworkInterface ni = NetworkInterface.getByInetAddress(local);
		if(ni != null){
			System.out.println("Ethernet Interface Exists");
		}
	}
}