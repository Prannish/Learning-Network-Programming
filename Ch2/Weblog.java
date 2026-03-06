import java.io.*;
import java.net.*;

public class Weblog{
	public static void main(String[] args) throws Exception{
		FileInputStream fin = new FileInputStream(args[0]);
		Reader in = new InputStreamReader(fin);
		BufferedReader bin = new BufferedReader(in);
		
		for(String entry = bin.readLine(); entry != null; entry = bin.readLine()){ //205.160.186.76
			int index = entry.indexOf(' ');
			String ip = entry.substring(0, index);
			String theRest = entry.substring(index);
			//read DNS
			InetAddress address = InetAddress.getByName(ip);
			System.out.println(address.getHostName() + theRest);
		}	
	}
}