package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Controls the rules and flow of the War card game. */
public class WarGame extends Game {
    private final WarPlayer playerOne;
    private final WarPlayer playerTwo;
    private int roundsPlayed;
    private WarPlayer winner;

    public WarGame(String firstName, String secondName) {
        super("War");
        validateNames(firstName, secondName);
        playerOne = new WarPlayer(firstName.trim());
        playerTwo = new WarPlayer(secondName.trim());
        addPlayer(playerOne);
        addPlayer(playerTwo);
        setupGame();
    }

    private void validateNames(String firstName, String secondName) {
        if (firstName == null || secondName == null
                || firstName.trim().isEmpty() || secondName.trim().isEmpty()) {
            throw new IllegalArgumentException("Both player names are required.");
        }
        if (firstName.trim().equalsIgnoreCase(secondName.trim())) {
            throw new IllegalArgumentException("Player names must be different.");
        }
    }

    private void setupGame() {
        Deck deck = new Deck();
        deck.shuffle();
        playerOne.receiveCards(deck.dealHalf());
        playerTwo.receiveCards(deck.dealHalf());
    }

    /** Plays one complete round and returns a message for the console. */
    public String playRound() {
        if (isGameOver()) {
            determineWinner();
            return "The game is already over.";
        }

        roundsPlayed++;
        List<PlayingCard> table = new ArrayList<>();
        PlayingCard firstCard = playerOne.playTopCard();
        PlayingCard secondCard = playerTwo.playTopCard();
        table.add(firstCard);
        table.add(secondCard);

        StringBuilder result = new StringBuilder();
        result.append("Round ").append(roundsPlayed).append("\n");
        result.append(playerOne.getPlayerID()).append(" plays ").append(firstCard).append("\n");
        result.append(playerTwo.getPlayerID()).append(" plays ").append(secondCard).append("\n");

        int comparison = firstCard.compareTo(secondCard);
        if (comparison > 0) {
            awardCards(playerOne, table);
            result.append(playerOne.getPlayerID()).append(" wins the round!");
        } else if (comparison < 0) {
            awardCards(playerTwo, table);
            result.append(playerTwo.getPlayerID()).append(" wins the round!");
        } else {
            result.append("WAR!\n").append(resolveWar(table));
        }

        result.append("\n").append(cardCountMessage());
        if (isGameOver()) {
            determineWinner();
            result.append("\nGame over! ").append(winner.getPlayerID()).append(" wins the game!");
        }
        return result.toString();
    }

    private String resolveWar(List<PlayingCard> table) {
        StringBuilder message = new StringBuilder();

        while (true) {
            // Each player needs up to four cards: three face down and one face up.
            int oneAvailable = playerOne.getCardCount();
            int twoAvailable = playerTwo.getCardCount();
            if (oneAvailable == 0 || twoAvailable == 0) {
                winner = oneAvailable > twoAvailable ? playerOne : playerTwo;
                awardCards(winner, table);
                return winner.getPlayerID() + " wins because the other player has no cards left.";
            }

            int faceDown = Math.min(3, Math.min(oneAvailable - 1, twoAvailable - 1));
            for (int i = 0; i < faceDown; i++) {
                table.add(playerOne.playTopCard());
                table.add(playerTwo.playTopCard());
            }

            PlayingCard firstWarCard = playerOne.playTopCard();
            PlayingCard secondWarCard = playerTwo.playTopCard();
            table.add(firstWarCard);
            table.add(secondWarCard);

            message.append(playerOne.getPlayerID()).append(" reveals ").append(firstWarCard).append("\n");
            message.append(playerTwo.getPlayerID()).append(" reveals ").append(secondWarCard).append("\n");

            int comparison = firstWarCard.compareTo(secondWarCard);
            if (comparison > 0) {
                awardCards(playerOne, table);
                message.append(playerOne.getPlayerID()).append(" wins the war!");
                return message.toString();
            }
            if (comparison < 0) {
                awardCards(playerTwo, table);
                message.append(playerTwo.getPlayerID()).append(" wins the war!");
                return message.toString();
            }
            message.append("Another tie! War continues...\n");
        }
    }

    private void awardCards(WarPlayer recipient, List<PlayingCard> table) {
        Collections.shuffle(table);
        recipient.collectCards(table);
        table.clear();
    }

    public boolean isGameOver() {
        return playerOne.getCardCount() == 0 || playerTwo.getCardCount() == 0;
    }

    private void determineWinner() {
        if (playerOne.getCardCount() > playerTwo.getCardCount()) {
            winner = playerOne;
        } else if (playerTwo.getCardCount() > playerOne.getCardCount()) {
            winner = playerTwo;
        }
    }

    @Override
    public void play() {
        while (!isGameOver()) {
            playRound();
        }
        declareWinner();
    }

    public String cardCountMessage() {
        return playerOne.getPlayerID() + ": " + playerOne.getCardCount() + " cards | "
                + playerTwo.getPlayerID() + ": " + playerTwo.getCardCount() + " cards";
    }

    @Override
    public void declareWinner() {
        determineWinner();
        if (winner != null) {
            System.out.println(winner.getPlayerID() + " wins the game!");
        }
    }

    public WarPlayer getPlayerOne() {
        return playerOne;
    }

    public WarPlayer getPlayerTwo() {
        return playerTwo;
    }

    public int getRoundsPlayed() {
        return roundsPlayed;
    }

    public WarPlayer getWinner() {
        return winner;
    }
}
