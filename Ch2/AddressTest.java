import java.net.*;

public class AddressTest{
    public static void main(String[] args) throws Exception{
            InetAddress ipAddress = InetAddress.getByName("google.com");     //146e::333f ->6       
            System.out.println("IP Version: " + getVersion(ipAddress));
    }

    public static int getVersion(InetAddress ia) {
        byte[] address = ia.getAddress();
        if (address.length == 4) {
            return 4;
        } else if (address.length == 16) {
            return 6;
        } else {
            return -1;
        }
    }
}
