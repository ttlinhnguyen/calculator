import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;

public class Test {
    /**
     * <p>
     * Create one client and run the test cases getting from the testing file.
     * </p>
     * <p>
     * <b>Format of the testing file:</b>
     * <code>val_1 val_2 ... val_n operator expected_output</code>
     * Each line is associated with one test case.
     * </p>
     * 
     * @param args the path to the testing file
     */
    public static void main(String args[]) {
        try {
            File f = new File(args[0]);
            Scanner reader = new Scanner(f);

            // Create 3 clients
            CalculatorClient client = new CalculatorClient();

            // Each line has format of: val_1 val_2 ... val_n operator expected_output
            while (reader.hasNextLine()) {
                String[] arr = reader.nextLine().split(" ");
                ArrayList<Integer> vals = new ArrayList<>();
                String op;
                int expectedOutput = 0;

                // input processing
                for (int i = 0; i < arr.length - 2; i++) {
                    vals.add(Integer.parseInt(arr[i]));
                }
                op = arr[arr.length - 2];
                expectedOutput = Integer.parseInt(arr[arr.length - 1]);

                // calculation
                int actualOutput = client.calculate(vals, op);

                // print out
                test(args[0], vals.toString(), op, expectedOutput, actualOutput);

            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Compares actual with expected output, and print the test case with a
     * passed/fail result.
     * 
     * @param filePath the path to the testing file
     * @param vals     the values that the client provides
     * @param op       the operator that the client provides
     * @param expected the expected result of the operation on <code>vals</code>
     *                 with operator <code>op</code>
     * @param actual   the actual result of the operation on <code>vals</code> with
     *                 operator <code>op</code>
     * @return print test case with a passed/fail result
     */
    public static void test(String filePath, String vals, String op, int expected, int actual) {
        String printTest = "\n" + filePath + "\n" + vals + " " + op + "\n";
        printTest += "Expected: " + expected + "\nActual: " + actual + "\n";
        if (actual == expected)
            printTest += "PASSED!\n";
        else
            printTest += "FAILED!\n";

        System.out.println(printTest);
    }
}
