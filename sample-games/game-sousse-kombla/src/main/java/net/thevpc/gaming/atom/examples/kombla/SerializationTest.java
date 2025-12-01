package net.thevpc.gaming.atom.examples.kombla;

import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.model.DefaultPlayer;
import net.thevpc.gaming.atom.model.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SerializationTest {
    public static void main(String[] args) {
        try {
            System.out.println("Testing serialization of DynamicGameModel...");

            List<DynamicGameModel.SpriteData> sprites = new ArrayList<>();
            sprites.add(new DynamicGameModel.SpriteData(1, "Person", 10.0, 20.0, 0.5, 1));
            sprites.add(new DynamicGameModel.SpriteData(2, "Bomb", 30.0, 40.0, 1.5, 1));

            List<Player> players = new ArrayList<>();
            DefaultPlayer p1 = new DefaultPlayer();
            p1.setId(1);
            p1.setName("Player1");
            players.add(p1);

            DynamicGameModel model = new DynamicGameModel(100L, sprites, players);

            // Serialize
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(model);
            oos.close();

            byte[] bytes = baos.toByteArray();
            System.out.println("Serialization successful. Size: " + bytes.length + " bytes");

            // Deserialize
            ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            DynamicGameModel deserializedModel = (DynamicGameModel) ois.readObject();

            System.out.println("Deserialization successful.");
            System.out.println("Frame: " + deserializedModel.getFrame());
            System.out.println("Sprites: " + deserializedModel.getSprites().size());
            System.out.println("Players: " + deserializedModel.getPlayers().size());
            System.out.println("First Sprite Kind: " + deserializedModel.getSprites().get(0).kind);

            if (deserializedModel.getSprites().size() == 2
                    && "Person".equals(deserializedModel.getSprites().get(0).kind)) {
                System.out.println("TEST PASSED");
            } else {
                System.out.println("TEST FAILED: Data mismatch");
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: Exception occurred");
            e.printStackTrace();
        }
    }
}
