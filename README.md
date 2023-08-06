# Assignment 1 - Intro Java RMI
A simple calculator that can perform the operation `min`, `max`, `gcd`, and `lcm` with simultaneous clients, each of which has a calculation stack stored on the server.
## Getting Started
To compile the programs and run the test case, run this command on the terminal:
```
make all
```
It will do the following:
```
make build          // compile files and run RMIRegistry
make server         // run server
make testSingle          // run test cases for a single client
make testMultiple   // run test cases for multiple clients
```
### Testing Guide
The `make testSingle` and `make testMultiple`, which interacts with `Test.java`, runs the following command:
```
java Test path_to_testing_file
```
Inside the testing file, each of its line needs to follow the following format:
```
val_1 val_2 val_3 ... val_n op expected_output
```
#### Example 
Input
```
// client.txt
4 2 6 lcm 2
1 2 min 1

// command
java Test client.txt
```
Output
```
client.txt
[4, 2, 6] lcm
Expected: 2
Actual: 2
PASSED!

client.txt
[1, 2] min
Expected: 1
Actual: 1
PASSED!
```
### Run clients
`Test.java` provides you how accurate the program does and shows you the passed/fail result. To get only the result, you can interact directly with `CalculatorClient.java`. It won't provide an expected output and thereby won't be tested against it.
```
java CalculatorClient val_1 val_2 val_3 ... val_n op
```
#### Example
Input 
```
java CalculatorClient 4 2 6 lcm
```
Output
```
2
```
The `make singleclients` and `make multipleclients` commands are based on this.
## Documentation
### Class: `Calculator.java`
#### Methods
* `String generateClientId()` Generates a random `clientId` and create a new stack assigning to that `clientId`
* `void pushValue(String clientId, int val)` Pushes a value onto the stack associated with the provided `clientId`
* `void pushOperation(String clientId, String operator)` Performs the operator in the stack associated with the provided `clientId` and pushes the result back on top. The supported operators are `min`, `max`, `gcd`, and `lcm`.
* `boolean isEmpty(String clientId)` Checks if the stack associated with the provided `clientId` has any values left.
* `int pop(String clientId)` Pops the topmost value out of the stack associated with the provided `clientId` and returns the value.
* `int delayPop(String clientId, int millis)` Pops the topmost value out of the stack associated with the provided `clientId` after `millis` milliseconds and returns the value.
### Class: `CalculatorClient.java`
#### Methods
* `int calculate(ArrayList<Integer> vals, String op)` Connects to the `CalculatorServer` and performs the operation.
* `void main(String[] args)` Calls and prints out the output of `calculate(ArrayList<Integer> vals, String op)` with the provided `args` as inputs.