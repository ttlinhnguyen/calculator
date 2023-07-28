all: build server clients

build:
	javac Calculator.java CalculatorImplementation.java CalculatorServer.java CalculatorClient.java
	rmiregistry &

server:
	java CalculatorServer &
	sleep 1

clients:
	java CalculatorClient 2 4 6 min
	java CalculatorClient 2 4 6 max
	java CalculatorClient 2 4 6 gcd
	java CalculatorClient 2 4 6 lcm

clean:
	rm *.class