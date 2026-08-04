package ca.sheridancollege.project;

import java.util.HashSet;
import java.util.Set;

/** Simple no-library test runner for the main game requirements. */
public class WarGameTest {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        run("Deck contains 52 cards", WarGameTest::deckHas52Cards);
        run("Deck contains 52 unique cards", WarGameTest::deckCardsAreUnique);
        run("Ace outranks King", WarGameTest::aceOutranksKing);
        run("Game deals 26 cards to each player", WarGameTest::gameDealsEvenly);
        run("One round keeps a total of 52 cards", WarGameTest::roundKeepsAllCards);
        run("Duplicate names are rejected", WarGameTest::duplicateNamesRejected);

        System.out.println("Passed: " + passed + " | Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void run(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (AssertionError ex) {
            failed++;
            System.out.println("FAIL: " + name + " - " + ex.getMessage());
        }
    }

    private static void deckHas52Cards() {
        assertTrue(new Deck().showCards().size() == 52, "Expected 52 cards.");
    }

    private static void deckCardsAreUnique() {
        Deck deck = new Deck();
        Set<String> cards = new HashSet<>();
        deck.showCards().forEach(card -> cards.add(card.toString()));
        assertTrue(cards.size() == 52, "Cards were duplicated.");
    }

    private static void aceOutranksKing() {
        PlayingCard ace = new PlayingCard(Rank.ACE, Suit.SPADES);
        PlayingCard king = new PlayingCard(Rank.KING, Suit.HEARTS);
        assertTrue(ace.compareTo(king) > 0, "Ace should outrank King.");
    }

    private static void gameDealsEvenly() {
        WarGame game = new WarGame("Simrah", "Vaqas");
        assertTrue(game.getPlayerOne().getCardCount() == 26, "Player one did not receive 26.");
        assertTrue(game.getPlayerTwo().getCardCount() == 26, "Player two did not receive 26.");
    }

    private static void roundKeepsAllCards() {
        WarGame game = new WarGame("Simrah", "Vaqas");
        game.playRound();
        int total = game.getPlayerOne().getCardCount() + game.getPlayerTwo().getCardCount();
        assertTrue(total == 52, "A card was lost during the round.");
    }

    private static void duplicateNamesRejected() {
        boolean rejected = false;
        try {
            new WarGame("Simrah", "simrah");
        } catch (IllegalArgumentException ex) {
            rejected = true;
        }
        assertTrue(rejected, "Duplicate names should be rejected.");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
