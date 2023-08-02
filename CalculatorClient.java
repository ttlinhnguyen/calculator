import java.util.ArrayList;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    private static String clientId;

    /**
     * Create a new client
     * 
     * @throws RemoteException
     */
    public CalculatorClient() throws RemoteException {
    }

    /**
     * Print out the result of the operation provided.
     * 
     * @param args format: <code>val_1 val_2 ... val_n operator</code>
     * @return print out the result of the operation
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
            for (int i = 0; i < args.length - 1; i++) {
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

    /**
     * Connects to server and runs the operation from provided inputs.
     * 
     * @param vals the <code>ArrayList</code> of integers which is to be worked on
     * @param op   the operator that is to be applied to <code>vals</code>
     * @return the result of the operation
     */
    public int calculate(ArrayList<Integer> vals, String op) {
        try {
            Registry reg = LocateRegistry.getRegistry();
            Calculator stub = (Calculator) reg.lookup("calculator");
            clientId = stub.generateClientId();

            // push values to stack
            for (int i = 0; i < vals.size(); i++) {
                stub.pushValue(clientId, vals.get(i));
            }

            stub.pushOperation(clientId, op);

            // return calculation
            if (!stub.isEmpty(clientId)) {
                int res = stub.pop(clientId);
                return res;
            }
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
        return -1;
    }

}
