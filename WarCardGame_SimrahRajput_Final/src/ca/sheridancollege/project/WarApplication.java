package ca.sheridancollege.project;

import java.util.Scanner;

/** Console entry point for the War card game. */
public class WarApplication {
    private static final int DEMO_ROUND_LIMIT = 200;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("================================");
        System.out.println("        WAR CARD GAME");
        System.out.println("================================");

        String firstName = readName(input, "Enter Player 1 name: ");
        String secondName;
        do {
            secondName = readName(input, "Enter Player 2 name: ");
            if (firstName.equalsIgnoreCase(secondName)) {
                System.out.println("The player names must be different.");
            }
        } while (firstName.equalsIgnoreCase(secondName));

        WarGame game = new WarGame(firstName, secondName);
        System.out.println("\nThe deck was shuffled and each player received 26 cards.");
        System.out.println(game.cardCountMessage());

        boolean keepPlaying = true;
        while (keepPlaying && !game.isGameOver() && game.getRoundsPlayed() < DEMO_ROUND_LIMIT) {
            System.out.print("\nPress ENTER to play a round or type Q to quit: ");
            String command = input.nextLine().trim();
            if (command.equalsIgnoreCase("q")) {
                keepPlaying = false;
            } else {
                System.out.println("\n" + game.playRound());
            }
        }

        if (game.isGameOver()) {
            game.declareWinner();
        } else if (game.getRoundsPlayed() >= DEMO_ROUND_LIMIT) {
            System.out.println("\nThe demonstration stopped after " + DEMO_ROUND_LIMIT + " rounds.");
            System.out.println("The player with more cards is currently ahead.");
            System.out.println(game.cardCountMessage());
        } else {
            System.out.println("\nGame ended by the player.");
            System.out.println(game.cardCountMessage());
        }
        System.out.println("Thank you for playing War!");
    }

    private static String readName(Scanner input, String prompt) {
        String name;
        do {
            System.out.print(prompt);
            name = input.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Please enter a name.");
            }
        } while (name.isEmpty());
        return name;
    }
}
