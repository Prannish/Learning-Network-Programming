import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class ListNetworkInterfaces {
    public static void main(String[] args) throws Exception {
		Enumeration<NetworkInterface> netinf = NetworkInterface.getNetworkInterfaces();
		
		while(netinf.hasMoreElements()){
			NetworkInterface nf = netinf.nextElement();
			System.out.println("Name : " + nf.getName());
			System.out.println("Display Name : " + nf.getDisplayName());
			System.out.println("Adapter Support : " + nf.isUp());
			System.out.println("Support Multicast : " + nf.supportsMulticast());
			System.out.println();
		}
    }
}
