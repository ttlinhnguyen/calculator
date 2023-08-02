import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    public void pushValue(String clientId, int val) throws RemoteException;
    public void pushOperation(String clientId, String operator) throws RemoteException;
    public int pop(String clientId) throws RemoteException;
    public boolean isEmpty(String clientId) throws RemoteException;
    public int delayPop(String clientId, int millis) throws RemoteException;
    public String generateClientId() throws RemoteException;        
}
