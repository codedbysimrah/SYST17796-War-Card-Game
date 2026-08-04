package ca.sheridancollege.project;

/** A regular playing card with one rank and one suit. */
public class PlayingCard extends Card implements Comparable<PlayingCard> {
    private final Rank rank;
    private final Suit suit;

    public PlayingCard(Rank rank, Suit suit) {
        if (rank == null || suit == null) {
            throw new IllegalArgumentException("Rank and suit cannot be null.");
        }
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    @Override
    public int compareTo(PlayingCard other) {
        return Integer.compare(rank.getValue(), other.rank.getValue());
    }

    @Override
    public String toString() {
        return pretty(rank.name()) + " of " + pretty(suit.name());
    }

    private String pretty(String text) {
        return text.charAt(0) + text.substring(1).toLowerCase();
    }
}
