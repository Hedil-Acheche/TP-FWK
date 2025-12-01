package net.thevpc.gaming.atom.examples.kombla.main.shared.model;

import net.thevpc.gaming.atom.model.Player;
import net.thevpc.gaming.atom.model.Sprite;

import java.io.Serializable;
import java.util.List;

/**
 * Created by vpc on 10/7/16.
 */
public class DynamicGameModel implements Serializable {
    private static final long serialVersionUID = 1L;

    public static class SpriteData implements Serializable {
        private static final long serialVersionUID = 1L;
        public int id;
        public String kind;
        public double x;
        public double y;
        public double direction;
        public int playerId;

        public SpriteData() {
        }

        public SpriteData(int id, String kind, double x, double y, double direction, int playerId) {
            this.id = id;
            this.kind = kind;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.playerId = playerId;
        }
    }

    long frame;
    List<SpriteData> sprites;
    java.util.List<Player> players;

    public DynamicGameModel() {

    }

    public DynamicGameModel(long frame, List<SpriteData> sprites, List<Player> players) {
        this.frame = frame;
        this.sprites = sprites;
        this.players = players;
    }

    public DynamicGameModel setFrame(long frame) {
        this.frame = frame;
        return this;
    }

    public DynamicGameModel setSprites(List<SpriteData> sprites) {
        this.sprites = sprites;
        return this;
    }

    public DynamicGameModel setPlayers(List<Player> players) {
        this.players = players;
        return this;
    }

    public long getFrame() {
        return frame;
    }

    public List<SpriteData> getSprites() {
        return sprites;
    }

    public List<Player> getPlayers() {
        return players;
    }
}
