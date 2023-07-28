import java.util.Stack;
import java.rmi.RemoteException;

public class CalculatorImplementation implements Calculator {
    private Stack<Integer> stack = new Stack<>();
    public CalculatorImplementation() throws RemoteException {}

    /* 
     * Pushes an integer value to the stack 
     * Parameters: val
     * Returns: none
    */
    public void pushValue(int val) throws RemoteException {
        stack.push(val);
    }
    
    /*
     * Pops all numbers from the stack and pushes the return result, responsive to the provided operation, into the stack
     * Parameters: operator from one of these: "min", "max", "gcd", and "lcm"
     * Returns: none 
     */
    public void pushOperation(String operator) throws RemoteException {
        if (isEmpty()) return;

        int res = pop();
        int next;
        while (!isEmpty()) {
            next = pop();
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
            }
        }
        pushValue(res);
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
    
    /*
     * Returns the topmost value of the stack.
     * Parameters: none
     * Returns: the topmost value of the stack
     */
    public int pop() throws RemoteException {
        return stack.pop();
    }
    
    /*
     * Returns whether the stack is empty or not
     * Parameters: none
     * Returns: a boolean of whether the stack is empty or not
     */
    public boolean isEmpty() throws RemoteException {
        return stack.empty();
    }
    
    /*
     * Waits a certain milliseconds and returns the topmost value of the stack.
     * Parameters: milliseconds to wait
     * Returns: the topmost value of the stack
     */
    public int delayPop(int millis) throws RemoteException {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return pop();
    }
}
