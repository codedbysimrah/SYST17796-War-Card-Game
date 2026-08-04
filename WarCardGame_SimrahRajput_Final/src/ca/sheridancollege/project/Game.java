/**
 * SYST 17796 Project base code, extended for the War card game.
 * Modified by Simrah Rajput, August 2026.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;

/** Base class for a game. */
public abstract class Game {
    private final String gameName;
    private ArrayList<Player> players;

    public Game(String givenName) {
        gameName = givenName;
        players = new ArrayList<>();
    }

    public String getGameName() {
        return gameName;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    protected void addPlayer(Player player) {
        players.add(player);
    }

    public abstract void play();
    public abstract void declareWinner();
}
