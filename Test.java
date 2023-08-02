import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.rmi.RemoteException;
import java.util.Scanner;

public class Test {
    public static void main(String args[]) {
        try {
            File f = new File(args[0]);
            Scanner reader = new Scanner(f);

            String printTest = "";
            // Create 3 clients
            CalculatorClient client = new CalculatorClient();

            // Each line has format of: val1 val2 ... op expectedOutput
            while (reader.hasNextLine()) {
                String[] arr = reader.nextLine().split(" ");
                ArrayList<Integer> vals = new ArrayList<>();
                String op;
                int expectedOutput=0;
                
                // input processing
                for (int i=0; i<arr.length-2; i++) {
                    vals.add(Integer.parseInt(arr[i]));
                }
                op = arr[arr.length-2];
                expectedOutput = Integer.parseInt(arr[arr.length-1]);

                // calculation
                int actualOutput = client.calculate(vals, op);
                printTest += "\nClient: " + args[0] + "\n";
                printTest += "Inputs: " + vals.toString() + "\n";
                printTest += "Operator: " + op + "\n";
                printTest += "Expected: " + expectedOutput + "\n";
                printTest += "Actual: " + actualOutput + "\n";
                if (actualOutput == expectedOutput) printTest += "PASSED!\n";
                else printTest += "FAILED!\n";
            }
            System.out.println(printTest);
            reader.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
