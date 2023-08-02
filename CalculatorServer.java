import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorServer {
    public CalculatorServer() throws RemoteException {}
    public static void main(String args[]) {
        try {
            // create a stub
            CalculatorImplementation implementation = new CalculatorImplementation();
            Calculator stub = (Calculator) UnicastRemoteObject.exportObject(implementation, 0);

            // bind stub in registry
            Registry reg = LocateRegistry.getRegistry();
            reg.rebind("calculator", stub);

            System.out.println("Stub bound! Server is ready.");
        } catch (Exception e) {
            System.err.println("System exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
