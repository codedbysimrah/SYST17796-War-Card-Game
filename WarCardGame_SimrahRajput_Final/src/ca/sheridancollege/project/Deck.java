package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

/** A standard 52-card deck. */
public class Deck extends GroupOfCards {
    public static final int STANDARD_SIZE = 52;

    public Deck() {
        super(STANDARD_SIZE);
        buildStandardDeck();
    }

    private void buildStandardDeck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                showCards().add(new PlayingCard(rank, suit));
            }
        }
    }

    /** Removes and returns half of the cards in the deck. */
    public List<PlayingCard> dealHalf() {
        List<PlayingCard> half = new ArrayList<>();
        int numberToDeal = Math.min(STANDARD_SIZE / 2, showCards().size());
        for (int i = 0; i < numberToDeal; i++) {
            half.add((PlayingCard) showCards().remove(0));
        }
        return half;
    }
}
