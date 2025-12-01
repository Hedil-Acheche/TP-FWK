package net.thevpc.gaming.atom.examples.kombla.main.shared.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * RMI Client Service Interface
 * This interface defines the callback methods that the server can invoke on the
 * client
 */
public interface RMIClientService extends Remote {
    /**
     * Called by the server when the game model changes
     * 
     * @param model the updated game model containing all sprites and players
     * @throws RemoteException if remote communication fails
     */
    void modelChanged(DynamicGameModel model) throws RemoteException;
}
