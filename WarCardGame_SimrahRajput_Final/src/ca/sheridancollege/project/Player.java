/**
 * SYST 17796 Project base code, extended for the War card game.
 * Modified by Simrah Rajput, August 2026.
 */
package ca.sheridancollege.project;

/** Base class for a player. */
public abstract class Player {
    private String playerID;

    public Player(String name) {
        playerID = name;
    }

    public String getPlayerID() {
        return playerID;
    }

    public void setPlayerID(String givenID) {
        playerID = givenID;
    }

    public abstract void play();
}
