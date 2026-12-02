package calculator;

import java.rmi.RemoteException;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorServer {
    public static void main(String[] args) throws RemoteException {
        // Create a new local registry and allow clients access via port 1099
        Registry registry = LocateRegistry.createRegistry(1099);

        // Create the actual remote object
        Calculator service = new CalculatorImpl();

        // Export the object to the RMI runtime, available through port 1100
        Calculator stub = (Calculator) UnicastRemoteObject.exportObject(service, 1100);

        // Register the stub with the registry
        registry.rebind("Calculator", stub);

        // Log successful startup
        System.out.println("Calculator server is ready!");
    }
}