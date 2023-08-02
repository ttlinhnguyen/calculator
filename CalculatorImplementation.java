import java.util.Map;
import java.util.HashMap;
import java.util.Stack;
import java.util.UUID;
import java.rmi.RemoteException;

public class CalculatorImplementation implements Calculator {
    private Map<String, Stack<Integer>> clientStacks;

    /**
     * Initialise the Calculator
     * @throws RemoteException
     */
    public CalculatorImplementation() throws RemoteException {
        clientStacks = new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    public String generateClientId() throws RemoteException {
        // Generate an id that doesn't exist in clientStacks
        String clientId = UUID.randomUUID().toString();
        while (clientStacks.containsKey(clientId))
            clientId = UUID.randomUUID().toString();

        clientStacks.put(clientId, new Stack<>());
        return clientId;
    }

    /**
     * {@inheritDoc}
     */
    public void pushValue(String clientId, int val) throws RemoteException {
        Stack<Integer> stack = clientStacks.getOrDefault(clientId, new Stack<>());
        stack.push(val);
        clientStacks.put(clientId, stack);
    }

    /**
     * {@inheritDoc}
     */
    public void pushOperation(String clientId, String operator) throws RemoteException {
        if (isEmpty(clientId))
            return;

        int res = pop(clientId);
        int next;
        while (!isEmpty(clientId)) {
            next = pop(clientId);
            switch (operator) {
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

    /**
     * {@inheritDoc}
     */
    public int pop(String clientId) throws RemoteException {
        Stack<Integer> stack = clientStacks.getOrDefault(clientId, new Stack<>());
        if (stack.isEmpty())
            return -1;
        int val = stack.pop();
        clientStacks.put(clientId, stack);
        return val;
    }

    /**
     * {@inheritDoc}
     */
    public boolean isEmpty(String clientId) throws RemoteException {
        Stack<Integer> stack = clientStacks.getOrDefault(clientId, new Stack<>());
        return stack.isEmpty();
    }

    /**
     * {@inheritDoc}
     */
    public int delayPop(String clientId, int millis) throws RemoteException {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return pop(clientId);
    }

    /**
     * Returns the greatest common divisor of two numbers. Cannot be accessed by
     * clients.
     * 
     * @return the greatest common divisor of <code>a</code> and <code>b</code>
     */
    private int gcd(int a, int b) {
        if (a == b)
            return a;
        if (a > b)
            return gcd(a - b, b);
        else
            return gcd(a, b - a);
    }

    /**
     * Returns the least common multiple of two numbers. Cannot be accessed by
     * clients
     * 
     * @return the least common multiple of <code>a</code> and <code>b</code>
     */
    private int lcm(int a, int b) {
        return a * b / gcd(a, b);
    }
}
