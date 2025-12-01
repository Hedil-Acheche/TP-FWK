package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * RMI Client DAO Implementation
 * Handles client-side RMI communication with the game server
 */
public class RMIMainClientDAO extends UnicastRemoteObject implements MainClientDAO, RMIClientService {
    private MainClientDAOListener listener;
    private AppConfig config;
    private RMIServerService serverService;
    private int playerId;

    public RMIMainClientDAO() throws RemoteException {
        super();
    }

    @Override
    public void start(MainClientDAOListener listener, AppConfig config) {
        this.listener = listener;
        this.config = config;
    }

    @Override
    public StartGameInfo connect() {
        try {
            // Construct RMI URL: rmi://hostname:port/serviceName
            String rmiUrl = "rmi://" + config.getServerAddress() + ":" + config.getServerPort() + "/KomblaServer";
            System.out.println("Attempting to connect to RMI server at: " + rmiUrl);

            // Lookup the remote server service
            serverService = (RMIServerService) Naming.lookup(rmiUrl);

            // Connect to the server, passing our client callback interface
            StartGameInfo startGameInfo = serverService.connect(config.getPlayerName(), this);
            this.playerId = startGameInfo.getPlayerId();

            System.out.println("Successfully connected to RMI server! Player ID: " + playerId);
            return startGameInfo;

        } catch (Exception e) {
            String errorMsg = "Failed to connect to RMI server at " + config.getServerAddress() + ":"
                    + config.getServerPort() +
                    "\n\nPossible causes:" +
                    "\n1. Server is not running - Start a server first (Host Game)" +
                    "\n2. Wrong server address - Check the server address field" +
                    "\n3. Wrong port number - Check the port number field" +
                    "\n4. RMI registry not running on server" +
                    "\n5. Firewall blocking connection" +
                    "\n\nError details: " + e.getMessage();
            System.err.println(errorMsg);
            throw new RuntimeException(errorMsg, e);
        }
    }

    @Override
    public void modelChanged(DynamicGameModel model) throws RemoteException {
        // This method is called by the server when the game state changes
        if (listener != null) {
            listener.onModelChanged(model);
        } else {
            System.err.println("[RMI Client] Warning: Listener is null, cannot propagate model update");
        }
    }

    @Override
    public void sendMoveLeft() {
        try {
            if (serverService != null) {
                serverService.moveLeft(playerId);
            }
        } catch (RemoteException e) {
            System.err.println("Failed to send move left command: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void sendMoveRight() {
        try {
            if (serverService != null) {
                serverService.moveRight(playerId);
            }
        } catch (RemoteException e) {
            System.err.println("Failed to send move right command: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void sendMoveUp() {
        try {
            if (serverService != null) {
                serverService.moveUp(playerId);
            }
        } catch (RemoteException e) {
            System.err.println("Failed to send move up command: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void sendMoveDown() {
        try {
            if (serverService != null) {
                serverService.moveDown(playerId);
            }
        } catch (RemoteException e) {
            System.err.println("Failed to send move down command: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void sendFire() {
        try {
            if (serverService != null) {
                serverService.fire(playerId);
            }
        } catch (RemoteException e) {
            System.err.println("Failed to send fire command: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
