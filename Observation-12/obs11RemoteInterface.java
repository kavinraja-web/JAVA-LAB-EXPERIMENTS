package observation;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface obs11RemoteInterface extends Remote {

    int add(String clientId, int a, int b) throws RemoteException;
}