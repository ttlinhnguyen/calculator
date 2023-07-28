import java.util.ArrayList;
import java.rmi.RemoteException;
// import java.rmi.registry.Registry;
// import java.rmi.registry.LocateRegistry;
import java.rmi.Naming;

public class CalculatorClient {
    private CalculatorClient() throws RemoteException {}
    /*
     * Parameters: host, numVals, val1, val2, ..., operator
     * Returns: print out the result of the operation
     */
    public static void main(String[] args) {
        // String host;
        String op;
        ArrayList<Integer> vals = new ArrayList<>();
        // Input processing
        if (args.length < 3) {
            op = null;
            System.err.println("Invalid inputs");
        } else {
            op = args[args.length - 1];
            int numVals = Integer.parseInt(args[0]);
            for (int i=1; i<1+numVals; i++) {
                vals.add(Integer.parseInt(args[i]));
            }
        }
        // Runs calculator
        try {
            // get stub via registry
            // Registry registry = LocateRegistry.getRegistry("127.0.0.1");
            // Calculator stub = (Calculator) registry.lookup("calculator");
            Calculator stub = (Calculator) Naming.lookup("calculator");

            // pushes values into calculator
            for (int i=0; i<vals.size(); i++) {
                stub.pushValue(vals.get(i));
            }
            // performs the operation
            stub.pushOperation(op);
            // gets & prints result
            if (!stub.isEmpty()) {
                int res = stub.pop();
                System.out.println(res);
            }
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
    
}
