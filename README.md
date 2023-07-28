# Assignment 1 - Intro Java RMI
## 1. Compile files and start RMIRegistry
Run this command on the terminal:
```
make build
```
## 2. Run a server
Run this command on the terminal:
```
make server
```
## 3. Run clients
Open a new terminal and run this command on the terminal:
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