package observation;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class obs11RemoteImplementation extends UnicastRemoteObject
        implements obs11RemoteInterface {

    private static final long serialVersionUID = 1L;

    public obs11RemoteImplementation() throws RemoteException {
        super();
    }

    @Override
    public int add(String clientId, int a, int b) throws RemoteException {

        int sum = a + b;

        System.out.println("Client ID: " + clientId);
        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);
        System.out.println("Sum: " + sum);
        System.out.println("----------------------");

        return sum;
    }
}