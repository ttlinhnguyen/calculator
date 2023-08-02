import java.util.Map;
import java.util.HashMap;
import java.util.Stack;
import java.util.UUID;
import java.rmi.RemoteException;

public class CalculatorImplementation implements Calculator {
    private Map<String, Stack<Integer>> clientStacks;
    public CalculatorImplementation() throws RemoteException {
        clientStacks = new HashMap<>();
    }

    public String generateClientId() throws RemoteException {
        String clientId = UUID.randomUUID().toString();
        while (clientStacks.containsKey(clientId)) clientId = UUID.randomUUID().toString();
        clientStacks.put(clientId, new Stack<>());
        return clientId;
    }

    /* 
     * Pushes an integer value to the stack 
     * Parameters: val
     * Returns: none
    */
    public void pushValue(String clientId, int val) throws RemoteException {
        Stack<Integer> stack = clientStacks.getOrDefault(clientId, new Stack<>());
        stack.push(val);
        clientStacks.put(clientId, stack);
    }
    
    /*
     * Pops all numbers from the stack and pushes the return result, responsive to the provided operation, into the stack
     * Parameters: operator from one of these: "min", "max", "gcd", and "lcm"
     * Returns: none 
     */
    public void pushOperation(String clientId, String operator) throws RemoteException {
        if (isEmpty(clientId)) return;

        int res = pop(clientId);
        int next;
        while (!isEmpty(clientId)) {
            next = pop(clientId);
            switch(operator) {
                case "min":
                    res = Math.min(res, next);
                    break;
                case "max":
                    res = Math.max(res, next);
                    break;
                case "gcd":
                    res = gcd(res, next);
                    break;
                case "lcm":
                    res = lcm(res, next);
                    break;
                default:
                    System.err.println("This operator is not supported.");
                    break;
            }
        }
        pushValue(clientId, res);
    }
    
    /*
     * Returns the topmost value of the stack.
     * Parameters: none
     * Returns: the topmost value of the stack
     */
    public int pop(String clientId) throws RemoteException {
        Stack<Integer> stack = clientStacks.getOrDefault(clientId, new Stack<>());
        if (stack.isEmpty()) return -1;
        int val = stack.pop();
        clientStacks.put(clientId, stack);
        return val;
    }
    
    /*
     * Returns whether the stack is empty or not
     * Parameters: none
     * Returns: a boolean of whether the stack is empty or not
     */
    public boolean isEmpty(String clientId) throws RemoteException {
        Stack<Integer> stack = clientStacks.getOrDefault(clientId, new Stack<>());
        return stack.isEmpty();
    }
    
    /*
     * Waits a certain milliseconds and returns the topmost value of the stack.
     * Parameters: milliseconds to wait
     * Returns: the topmost value of the stack
     */
    public int delayPop(String clientId, int millis) throws RemoteException {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return pop(clientId);
    }

    /*
     * Returns the greatest common divisor of two numbers.
     * Parameters: two integers
     * Returns: the greatest common divisor of the parameters
     */
    private int gcd(int a, int b) {
        if (a == b) return a;
        if (a>b) return gcd(a-b, b);
        else return gcd(a, b-a);
    }
    
    /*
     * Returns the least common multiple of two numbers.
     * Parameters: two integers
     * Returns: the least common multiple of the parameters
     */
    private int lcm(int a, int b) {
        return a * b / gcd(a, b);
    }
}
