/**
 * SYST 17796 Project base code, extended for the War card game.
 * Modified by Simrah Rajput, August 2026.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;

/** Represents a reusable collection of cards. */
public class GroupOfCards {
    private final ArrayList<Card> cards;
    private int size;

    public GroupOfCards(int givenSize) {
        size = givenSize;
        cards = new ArrayList<>(givenSize);
    }

    public ArrayList<Card> showCards() {
        return cards;
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public int getSize() {
        return size;
    }

    public void setSize(int givenSize) {
        size = givenSize;
    }
}
