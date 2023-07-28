# Assignment 1 - Intro Java RMI
## Quick install
Run this command on the terminal:
```
make all
```
This should run a server and creates some testing clients.
## Installing in details
Run this command on the terminal:
```
make build
```
This should compile all the files. Now, run the server:
```
make server
```
Then, open a new terminal and create a client following this command:
```
java CalculatorClient <number of values> <value1 value2 ...> <operator>

// example
java Calculator 3 4 5 6 gcd
```
where \<operator\> is limited to min, max, gcd, and lcm.<br>
Or run the provided tests using this command:
```
make clients
```