package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Minimal RMI service implementation.
 * All remote calls are delegated to the owning {@link RMIMainServerDAO}.
 */
public class RMIServerServiceImpl extends UnicastRemoteObject implements RMIServerService {

    private final RMIMainServerDAO dao;

    public RMIServerServiceImpl(RMIMainServerDAO dao) throws RemoteException {
        super();
        this.dao = dao;
    }

    @Override
    public StartGameInfo connect(String playerName, RMIClientService client) throws RemoteException {
        return dao.connect(playerName, client);
    }

    @Override
    public void moveRight(int playerId) throws RemoteException {
        MainServerDAOListener listener = dao.getListener();
        if (listener != null) {
            listener.onReceiveMoveRight(playerId);
        }
    }

    @Override
    public void moveLeft(int playerId) throws RemoteException {
        MainServerDAOListener listener = dao.getListener();
        if (listener != null) {
            listener.onReceiveMoveLeft(playerId);
        }
    }

    @Override
    public void moveUp(int playerId) throws RemoteException {
        MainServerDAOListener listener = dao.getListener();
        if (listener != null) {
            listener.onReceiveMoveUp(playerId);
        }
    }

    @Override
    public void moveDown(int playerId) throws RemoteException {
        MainServerDAOListener listener = dao.getListener();
        if (listener != null) {
            listener.onReceiveMoveDown(playerId);
        }
    }

    @Override
    public void fire(int playerId) throws RemoteException {
        MainServerDAOListener listener = dao.getListener();
        if (listener != null) {
            listener.onReceiveReleaseBomb(playerId);
        }
    }
}