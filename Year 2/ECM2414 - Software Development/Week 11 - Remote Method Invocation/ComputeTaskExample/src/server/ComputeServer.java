package server;

import compute.Compute;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ComputeServer {
    public static void main(String[] args) throws RemoteException {
        ComputeServer server = new ComputeServer();

        server.run();
    }

    public void run() throws RemoteException {
        printAppTitle();

        // Create the RMI registry
        Registry registry = LocateRegistry.createRegistry(5000);

        // Create the remote service
        Compute engine = new ComputeEngine();
        
        // Export the service to be available for RMI
        Compute stub = (Compute) UnicastRemoteObject.exportObject(engine, 5005);

        // Add this service to the registry
        registry.rebind("Compute", stub);

        System.out.println("Compute server up and running!");
    }
    
    private void printAppTitle() {
        // Clear the screen and output the app title
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("=== Distributed Computing using RMI - SERVER ===");
    }
}
