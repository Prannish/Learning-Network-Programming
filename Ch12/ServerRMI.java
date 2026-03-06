//ServerRMI.java
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerRMI {
    public static void main(String[] args) {
        try {
            AdderImpl adder = new AdderImpl();
            Registry registry = LocateRegistry.createRegistry(8899);
            registry.rebind("Adder", adder);
            System.out.println("Server ready");
        
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
