//NAME:YOKESHWARAN A, REGNO:2117250020528//
package expt12;
import java.rmi.*;

public interface RemoteInterface extends Remote {
    String processRequest(String clientId, int duration) throws RemoteException;
}