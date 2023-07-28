import java.rmi.RemoteException;
// import java.rmi.registry.LocateRegistry;
// import java.rmi.registry.Registry;
import java.rmi.Naming;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorServer {
    public CalculatorServer() throws RemoteException {}
    public static void main(String args[]) {
        try {
            // System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            // create a stub
            CalculatorImplementation implementation = new CalculatorImplementation();
            Calculator stub = (Calculator) UnicastRemoteObject.exportObject(implementation, 0);

            // bind stub in registry
            // Registry registry = LocateRegistry.getRegistry("127.0.0.1");
            Naming.rebind("calculator", stub);

            System.out.println("Stub bound! Server is ready.");
        } catch (Exception e) {
            System.err.println("System exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
