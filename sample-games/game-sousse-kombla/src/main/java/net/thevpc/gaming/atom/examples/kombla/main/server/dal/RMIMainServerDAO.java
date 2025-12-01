package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import net.thevpc.gaming.atom.examples.kombla.main.server.engine.MainServerEngine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Minimal server DAO for RMI.
 * It creates the RMI registry, binds an RMIServerServiceImpl instance and
 * implements the MainServerDAO interface required by the engine.
 */
public class RMIMainServerDAO implements MainServerDAO {

    private final Map<Integer, RMIClientService> clients = Collections.synchronizedMap(new HashMap<>());
    private DynamicGameModel model = new DynamicGameModel();
    private RMIServerServiceImpl rmiService;
    private MainServerDAOListener listener;

    public RMIMainServerDAO() {
        try {
            // Try to get existing registry first, create if it doesn't exist
            Registry registry;
            try {
                registry = LocateRegistry.getRegistry(1099);
                // Test if registry is accessible
                registry.list();
                System.out.println("[RMI] Using existing RMI registry on port 1099");
            } catch (Exception e) {
                // Registry doesn't exist, create it
                registry = LocateRegistry.createRegistry(1099);
                System.out.println("[RMI] Created new RMI registry on port 1099");
            }

            // instantiate the service implementation and bind it
            rmiService = new RMIServerServiceImpl(this);
            registry.rebind("KomblaServer", rmiService);
            System.out.println("[RMI] Server bound as 'KomblaServer' on port 1099");
        } catch (Exception e) {
            throw new RuntimeException("Failed to start RMI server", e);
        }
    }

    // ---------------------------------------------------------------------
    // Methods called by RMIServerServiceImpl (delegated from client)
    // ---------------------------------------------------------------------
    public StartGameInfo connect(String playerName, RMIClientService client) throws RemoteException {
        if (listener == null) {
            throw new RemoteException("Server not started yet");
        }
        StartGameInfo info = listener.onReceivePlayerJoined(playerName);
        if (info != null) {
            clients.put(info.getPlayerId(), client);
            System.out.println("[RMI] Player connected: " + playerName + " (id=" + info.getPlayerId() + ")");

            // Send initial model to the newly connected client
            try {
                if (model != null) {
                    client.modelChanged(model);
                    System.out.println("[RMI] Sent initial model to player " + info.getPlayerId());
                }
            } catch (RemoteException e) {
                System.err.println("[RMI] Failed to send initial model: " + e.getMessage());
            }
        }
        return info;
    }

    public MainServerDAOListener getListener() {
        return listener;
    }

    private void broadcastModel() {
        synchronized (clients) {
            for (RMIClientService cb : clients.values()) {
                try {
                    cb.modelChanged(model);
                } catch (RemoteException ignored) {
                    // remove client?
                }
            }
        }
    }

    // ---------------------------------------------------------------------
    // MainServerDAO interface (engine) ------------------------------------
    @Override
    public void start(MainServerDAOListener listener, AppConfig properties) {
        this.listener = listener;
        System.out.println("[RMI] Server DAO started with listener: " + listener);
    }

    @Override
    public void sendModelChanged(DynamicGameModel model) {
        this.model = model;
        new Thread(() -> broadcastModel()).start();
    }
}
