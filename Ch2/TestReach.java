//TestReach.java
import java.net.*;
public class TestReach{
	public static void main(String[] args) throws Exception{
		InetAddress address = InetAddress.getByName("127.0.0.1");
		if(address.isLoopbackAddress()){
			System.out.println(address + " is loopback address");
		}else{
			System.out.println(address + "is not a loopback address");
		}
	}
}
