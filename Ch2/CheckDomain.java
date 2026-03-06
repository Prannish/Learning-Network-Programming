//CheckDomain.java
import java.net.*;
public class CheckDomain{
	public static void main(String[] args) throws Exception{
		InetAddress google = InetAddress.getByName("google.com");
		InetAddress drive = InetAddress.getByName("drive.google.com");
		if(google.equals(drive)){
			System.out.println("google.com and google.org are same");
		}else{
			System.out.println("google.com and drive.google.com are not same");
		}
	}
}