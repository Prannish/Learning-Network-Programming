//Adder.java
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Adder extends Remote {
    int add(int x, int y) throws RemoteException;
	int sub(int x, int y) throws RemoteException;   
}
