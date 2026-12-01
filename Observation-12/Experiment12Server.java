package observation;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class obs12server {

    public static void main(String[] args) {

        try {

            obs11RemoteImplementation obj = new obs11RemoteImplementation();

            Registry registry;

            try {
                registry = LocateRegistry.createRegistry(1099);
                System.out.println("Registry created on port 1099");

            } catch (java.rmi.server.ExportException e) {

                registry = LocateRegistry.getRegistry(1099);
                registry.list();

                System.out.println("Using existing registry");
            }

            registry.rebind("TaskServer", obj);

            System.out.println("Addition Server is ready...");
            System.out.println("Waiting for clients...");

        } catch (Exception e) {

            System.out.println("Server Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}