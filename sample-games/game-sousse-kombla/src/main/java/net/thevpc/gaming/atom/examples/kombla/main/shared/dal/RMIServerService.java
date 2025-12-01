package net.thevpc.gaming.atom.examples.kombla.main.shared.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * RMI Server Service Interface
 * This interface defines the remote methods that the server exposes to clients
 */
public interface RMIServerService extends Remote {
    /**
     * Connect a new player to the game
     * 
     * @param playerName    the name of the player
     * @param clientService the client's remote callback interface
     * @return StartGameInfo containing playerId and maze layout
     * @throws RemoteException if remote communication fails
     */
    StartGameInfo connect(String playerName, RMIClientService clientService) throws RemoteException;

    /**
     * Move player right
     * 
     * @param playerId the player's ID
     * @throws RemoteException if remote communication fails
     */
    void moveRight(int playerId) throws RemoteException;

    /**
     * Move player left
     * 
     * @param playerId the player's ID
     * @throws RemoteException if remote communication fails
     */
    void moveLeft(int playerId) throws RemoteException;

    /**
     * Move player up
     * 
     * @param playerId the player's ID
     * @throws RemoteException if remote communication fails
     */
    void moveUp(int playerId) throws RemoteException;

    /**
     * Move player down
     * 
     * @param playerId the player's ID
     * @throws RemoteException if remote communication fails
     */
    void moveDown(int playerId) throws RemoteException;

    /**
     * Fire/release bomb
     * 
     * @param playerId the player's ID
     * @throws RemoteException if remote communication fails
     */
    void fire(int playerId) throws RemoteException;
}
