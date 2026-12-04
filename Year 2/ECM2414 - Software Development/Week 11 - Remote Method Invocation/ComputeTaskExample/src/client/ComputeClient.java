package client;

import compute.Compute;
import compute.Task;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ComputeClient {
    public static void main(String[] args) throws RemoteException, NotBoundException {
        ComputeClient client = new ComputeClient();

        client.run();
    }

    public void run() throws RemoteException, NotBoundException {
        printAppTitle();

        // Download the registry from the server
        Registry registry = LocateRegistry.getRegistry("localhost", 5000);

        // Obtain the remote reference to the compute service
        Compute engine = (Compute) registry.lookup("Compute");

        // Create a new multiply task
        Task<Integer> task = new MultiplyTask(10, 2);

        // Perform the multiplication on the server
        Integer result = (Integer) engine.executeTask(task);

        System.out.printf("Result: %d", result.intValue());
    }
    
    private void printAppTitle() {
        // Clear the screen and output the app title
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("=== Distributed Computing using RMI - CLIENT ===");
    }
}
