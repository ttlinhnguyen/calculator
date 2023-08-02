import java.util.ArrayList;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    // private static final ThreadLocal<String> idHolder = new ThreadLocal<>();
    private static String clientId;
    public CalculatorClient() throws RemoteException {}
    /*
     * Parameters: host, numVals, val1, val2, ..., operator
     * Returns: print out the result of the operation
     */
    public static void main(String[] args) {
        String op;
        ArrayList<Integer> vals = new ArrayList<>();
        // Input processing
        if (args.length < 3) {
            op = null;
            System.err.println("Invalid inputs");
        } else {
            op = args[args.length - 1];
            for (int i=0; i<args.length-1; i++) {
                vals.add(Integer.parseInt(args[i]));
            }
        }
        try {
            CalculatorClient client = new CalculatorClient();
            System.out.println(vals.toString() + " " + op + " " + client.calculate(vals, op));
        } catch (RemoteException e) {
            // e.printStackTrace();
        }
    }

    public int calculate(ArrayList<Integer> vals, String op) {
        try {
            Registry reg = LocateRegistry.getRegistry();
            Calculator stub = (Calculator) reg.lookup("calculator");
            
            clientId = stub.generateClientId();
            // push values to stack
            for (int i=0; i<vals.size(); i++) {
                stub.pushValue(clientId, vals.get(i));
            }
    
            stub.pushOperation(clientId, op);

            // return calculation
            if (!stub.isEmpty(clientId)) {
                int res = stub.pop(clientId);
                return res;
            } else return -1;
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
            return -1;
        }
    }
    
}
