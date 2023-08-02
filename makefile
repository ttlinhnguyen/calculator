all: build server testSingle testMultiple

build:
	javac *.java
	rmiregistry &

server:
	java CalculatorServer &
	sleep 1

testSingle:
	java Test client1.txt &
	echo -n Testing a single client:

testMultiple:
	java Test client1.txt &
	java Test client2.txt &
	java Test client3.txt &
	echo -n Testing multiple clients:


singleclients:
	java CalculatorClient 4 6 min
	java CalculatorClient 4 6 max
	java CalculatorClient 4 6 gcd
	java CalculatorClient 4 6 lcm

multipleclients:
	java CalculatorClient 4 6 min &
	java CalculatorClient 1 2 max &
	java CalculatorClient 3 5 gcd &
	java CalculatorClient 7 8 lcm

clean:
	rm *.class