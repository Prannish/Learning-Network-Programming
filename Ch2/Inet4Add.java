//Inet4Add.java
import java.net.Inet4Address;
import java.net.*;
import java.util.Arrays;
public class Inet4Add {
	public static void main(String args[]) throws Exception{
		String url = "google.com";
		Inet4Address ip1 = (Inet4Address) Inet4Address.getByName(url);
		Inet4Address ip2 = (Inet4Address) InetAddress.getByName("yahoo.com");
		
		System.out.println("Address : " + Arrays.toString(ip1.getAddress()));		
		System.out.println("Host Address : " + ip1.getHostAddress());
		System.out.println("ip1==ip2 : " + ip1.equals(ip2));
	}
}
