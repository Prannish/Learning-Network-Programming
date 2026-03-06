import java.util.*;
import java.net.*;
public class INetAdd{
	public static void main(String[] args) throws Exception{
		InetAddress inet = InetAddress.getByName("www.facebook.com");
		
		System.out.println("Host Details : " + inet);
		System.out.println("Host Name : " + inet.getHostName());
		System.out.println("Canonical Host Name : " + inet.getCanonicalHostName());
		System.out.println("Host Address : " + inet.getHostAddress());
		
		System.out.println("Localhost Details : " + inet.getLocalHost());
	}
}

