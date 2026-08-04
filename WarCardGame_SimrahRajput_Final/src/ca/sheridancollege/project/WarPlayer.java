package ca.sheridancollege.project;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;

/** A player in War who owns a queue of cards. */
public class WarPlayer extends Player {
    private final Deque<PlayingCard> cards;

    public WarPlayer(String name) {
        super(name);
        cards = new ArrayDeque<>();
    }

    public void receiveCards(Collection<PlayingCard> newCards) {
        cards.addAll(newCards);
    }

    public PlayingCard playTopCard() {
        return cards.pollFirst();
    }

    public void collectCards(Collection<PlayingCard> wonCards) {
        cards.addAll(wonCards);
    }

    public int getCardCount() {
        return cards.size();
    }

    public boolean hasCards(int required) {
        return cards.size() >= required;
    }

    @Override
    public void play() {
        playTopCard();
    }
}
