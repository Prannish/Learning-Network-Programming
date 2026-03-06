//ClientRMI.java;
import java.rmi.Naming;

public class ClientRMI {
    public static void main(String[] args) {
        try {
            Adder stub = (Adder) Naming.lookup("rmi://localhost:8899/Adder");
            System.out.println("Sum: " + stub.add(20, 10));
			System.out.println("Sub: " + stub.sub(20, 10));
			
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
