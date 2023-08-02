import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    /**
     * Generates a random client id that doesn't exist in <code>clientStacks</code>.
     * 
     * @return a random generated <code>String</code> to be used as a client id
     */
    public String generateClientId() throws RemoteException; 
    
    /**
     * Adds an integer value on top of the stack which maps with
     * <code>clientId</code>.
     * 
     * @param clientId the client id associated with the stack where the value is
     *                 pushed onto
     * @param val      value to be added onto the stack
     */
    public void pushValue(String clientId, int val) throws RemoteException;
    
    /**
     * Pops all numbers from the stack and pushes the return result, responsive to
     * the provided operation, into the stack. The stack maps with
     * <code>clientId</code>.
     * 
     * @param clientId the client id associated with the stack where the operator is
     *                 performed
     * @param operator one of these options: "min", "max", "gcd", and
     *                 "lcm"
     */
    public void pushOperation(String clientId, String operator) throws RemoteException;

    /**
     * Returns the topmost value of the stack, which maps with
     * <code>clientId</code>.
     * 
     * @param clientId the client id associated with the stack where the value is
     *                 popped
     * @return the topmost value of the stack
     */
    public int pop(String clientId) throws RemoteException;

    /**
     * Checks whether the stack, which maps with <code>clientId</code>, is empty or
     * not.
     * 
     * @param clientId the client id associated with the stack where is checked
     *                 against with
     * @return <code>true</code> if the stack is empty, otherwise
     *         <code>false</code>.
     */
    public boolean isEmpty(String clientId) throws RemoteException;

    /**
     * Waits a <code>millis</code> milliseconds and returns the topmost value of the
     * stack,
     * which maps with <code>clientId</code>.
     * 
     * @param clientId the client id associated with the stack where the value is
     *                 popped
     * @param millis   the amount of milliseconds to wait
     * @return the topmost value of the stack
     */
    public int delayPop(String clientId, int millis) throws RemoteException;       
}
