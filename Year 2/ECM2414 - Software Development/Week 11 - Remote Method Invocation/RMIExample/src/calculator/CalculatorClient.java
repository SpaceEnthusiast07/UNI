package calculator;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    public static void main(String[] args) throws RemoteException, NotBoundException {
        // Connect to the registry on the server
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);

        // Retrieve the address of the Calculator object from the registry
        Calculator calculator = (Calculator) registry.lookup("Calculator");

        // FINALLY, invoke the remote method add
        int result = calculator.add(3, 5);

        // Log the result
        System.out.printf("Result: %d\n", result);
    }
}
