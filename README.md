# Assignment 1 - Intro Java RMI
## I. Quick install
Run this command on the terminal:
```
make all
```
It will run 4 following commands:
```
make build          // compile files and run RMIRegistry
make server         // run server
make test           // run test cases for a single client
make testMultiple   // run test cases for multiple clients
```
## II. Command for testing
The 'make testSingle' and 'make testMultiple', which interacts with Test.java, runs the following command:
```
java Test path_to_testing_file
```
Inside the testing file, each of its line needs to follow the following format:
```
val_1 val_2 val_3 ... val_n op expected_output
```
Alternatively, you can use 'make singleclients' and 'make multipleclients', which interacts directly with CalculatorClient.java.
It won't provide an expected output and thereby won't be tested against it.
```
java CalculatorClient val_1 val_2 val_3 ... val_n op
```