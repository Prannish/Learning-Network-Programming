//AllNetInterfaceByName.java
import java.net.*;
import java.util.*;

public class AllNetInterfaceByName{
	public static void main(String[] args) throws Exception{
		Enumeration <NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
		int n = 1;
		while(interfaces.hasMoreElements()){
			System.out.print(n);
			NetworkInterface ni = interfaces.nextElement();
			System.out.println("-> " + ni);
			n++;
		}
	}
}