package observation;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class obs12client {

    public static void main(String[] args) {

        String serverIP = "10.35.142.243"; // Server IP

        try (Scanner sc = new Scanner(System.in)) {

            Registry registry =
                    LocateRegistry.getRegistry(serverIP, 1099);

            obs11RemoteInterface server =
                    (obs11RemoteInterface) registry.lookup("TaskServer");

            System.out.print("Enter Client ID: ");
            String clientId = sc.nextLine();

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = server.add(clientId, a, b);

            System.out.println("\nClient ID: " + clientId);
            System.out.println("Addition Result = " + result);

        } catch (Exception e) {

            System.out.println("Client Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 
    }
}