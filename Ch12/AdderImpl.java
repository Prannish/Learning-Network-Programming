//AdderImpl.java
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class AdderImpl extends UnicastRemoteObject implements Adder {
    protected AdderImpl() throws RemoteException {
        super();
    }

    @Override
    public int add(int x, int y) throws RemoteException {
        return x * y;
    }
	
	@Override
    public int sub(int x, int y) throws RemoteException {
        return x / y;
    }
}
